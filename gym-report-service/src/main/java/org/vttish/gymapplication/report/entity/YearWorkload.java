package org.vttish.gymapplication.report.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class YearWorkload {

  private int year;

  private List<MonthlyWorkload> months = new ArrayList<>();

  public YearWorkload(int year) {
    this.year = year;
    this.months = new ArrayList<>();
  }

  public Optional<MonthlyWorkload> findMonth(int month) {
    return months.stream()
        .filter(m -> m.getMonth() == month)
        .findFirst();
  }

  public MonthlyWorkload findOrCreateMonth(int month) {
    return findMonth(month).orElseGet(() -> {
      MonthlyWorkload created = new MonthlyWorkload(month, 0);
      months.add(created);

      return created;
    });
  }

  public void removeMonth(MonthlyWorkload monthlyWorkload) {
    months.remove(monthlyWorkload);
  }

  public boolean isEmpty() {
    return months.isEmpty();
  }
}
