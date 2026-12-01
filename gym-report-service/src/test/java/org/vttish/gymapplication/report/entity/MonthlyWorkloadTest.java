package org.vttish.gymapplication.report.entity;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class MonthlyWorkloadTest {

  @Test
  void shouldHandleWorkloadBusinessLogic() {
    MonthlyWorkload workload = new MonthlyWorkload(6, 60);

    assertEquals(6, workload.getMonth());
    assertEquals(60, workload.getTrainingsSummaryDuration());
    assertFalse(workload.isEmpty());

    workload.addDuration(30);
    assertEquals(90, workload.getTrainingsSummaryDuration());

    workload.subtractDuration(40);
    assertEquals(50, workload.getTrainingsSummaryDuration());

    workload.subtractDuration(50);
    assertTrue(workload.isEmpty());
  }
}
