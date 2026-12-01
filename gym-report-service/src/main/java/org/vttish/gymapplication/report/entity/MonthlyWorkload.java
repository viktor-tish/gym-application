package org.vttish.gymapplication.report.entity;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Getter
public class MonthlyWorkload {

  private int month;

  private int trainingsSummaryDuration;

  public void addDuration(int duration) {
    this.trainingsSummaryDuration += duration;
  }

  public void subtractDuration(int duration) {
    this.trainingsSummaryDuration =
        Math.max(0, this.trainingsSummaryDuration - Math.max(0, duration));
  }

  public boolean isEmpty() {
    return trainingsSummaryDuration == 0;
  }
}
