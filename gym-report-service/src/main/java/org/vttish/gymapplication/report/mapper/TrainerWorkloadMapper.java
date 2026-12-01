package org.vttish.gymapplication.report.mapper;

import java.time.Month;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.vttish.gymapplication.report.dto.MonthlyWorkloadItemResponseDto;
import org.vttish.gymapplication.report.dto.TrainerWorkloadResponseDto;
import org.vttish.gymapplication.report.dto.YearWorkloadItemResponseDto;
import org.vttish.gymapplication.report.entity.MonthlyWorkload;
import org.vttish.gymapplication.report.entity.TrainerProfile;
import org.vttish.gymapplication.report.entity.YearWorkload;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.ERROR
)
public interface TrainerWorkloadMapper {

  @Mapping(target = "username", source = "username")
  @Mapping(target = "firstName", source = "firstName")
  @Mapping(target = "lastName", source = "lastName")
  @Mapping(target = "isActive", source = "active")
  @Mapping(target = "years", source = "years")
  TrainerWorkloadResponseDto toTrainerWorkloadResponseDto(TrainerProfile profile);

  default List<YearWorkloadItemResponseDto> toYearWorkloadList(List<YearWorkload> years) {
    if (years == null) {
      return Collections.emptyList();
    }

    return years.stream()
        .sorted(Comparator.comparingInt(YearWorkload::getYear))
        .map(y -> new YearWorkloadItemResponseDto(
            y.getYear(), toMonthlyWorkloadList(y.getMonths()))
        ).toList();
  }

  default List<MonthlyWorkloadItemResponseDto> toMonthlyWorkloadList(List<MonthlyWorkload> months) {
    if (months == null) {
      return Collections.emptyList();
    }

    return months.stream()
        .sorted(Comparator.comparingInt(MonthlyWorkload::getMonth))
        .map(m -> new MonthlyWorkloadItemResponseDto(
            Month.of(m.getMonth()).name(), m.getTrainingsSummaryDuration())
        ).toList();
  }
}
