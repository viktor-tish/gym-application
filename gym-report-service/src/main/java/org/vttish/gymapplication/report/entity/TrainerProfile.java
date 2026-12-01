package org.vttish.gymapplication.report.entity;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.index.CompoundIndexes;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "trainer_profiles")
@CompoundIndexes({
    @CompoundIndex(name = "trainer_first_last_name_idx", def = "{'firstName': 1, 'lastName': 1}")
})
@NoArgsConstructor
@Getter
public class TrainerProfile {

  @Id
  private String id;

  @Indexed(unique = true)
  private String username;

  @Version
  private Integer version;

  private String firstName;

  private String lastName;

  private Boolean status;

  private List<YearWorkload> years = new ArrayList<>();

  public TrainerProfile(String username, String firstName, String lastName, Boolean status) {
    this.username = username;
    this.firstName = firstName;
    this.lastName = lastName;
    this.status = status;
  }

  public List<YearWorkload> getYears() {
    return years != null ? years : Collections.emptyList();
  }

  public Boolean isActive() {
    return status != null && status;
  }

  public void syncProfile(String firstName, String lastName, Boolean status) {
    this.firstName = firstName;
    this.lastName = lastName;
    this.status = status;
  }

  public void recordTraining(LocalDate date, int duration) {
    YearWorkload yearWorkload = findOrCreateYear(date.getYear());
    MonthlyWorkload monthlyWorkload = yearWorkload.findOrCreateMonth(date.getMonthValue());

    monthlyWorkload.addDuration(duration);
  }

  public void cancelTraining(LocalDate date, int duration) {
    findYear(date.getYear()).ifPresent(yearWorkload -> {
      yearWorkload.findMonth(date.getMonthValue()).ifPresent(monthlyWorkload -> {
        monthlyWorkload.subtractDuration(duration);

        if (monthlyWorkload.isEmpty()) {
          yearWorkload.removeMonth(monthlyWorkload);
        }

      });

      if (yearWorkload.isEmpty()) {
        years.remove(yearWorkload);
      }
    });
  }

  public Optional<YearWorkload> findYear(int year) {
    return getYears().stream()
        .filter(y -> y.getYear() == year)
        .findFirst();
  }

  private YearWorkload findOrCreateYear(int year) {
    return findYear(year).orElseGet(() -> {
      YearWorkload created = new YearWorkload(year);

      if (years == null) {
        years = new ArrayList<>();
      }

      years.add(created);
      return created;
    });
  }
}
