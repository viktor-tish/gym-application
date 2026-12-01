package org.vttish.gymapplication.report.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.vttish.gymapplication.report.dto.TrainerWorkloadResponseDto;
import org.vttish.gymapplication.report.dto.UpdateTrainerWorkloadRequestDto;
import org.vttish.gymapplication.report.entity.TrainerProfile;
import org.vttish.gymapplication.report.exception.ResourceNotFoundException;
import org.vttish.gymapplication.report.logging.Loggable;
import org.vttish.gymapplication.report.mapper.TrainerWorkloadMapper;
import org.vttish.gymapplication.report.repository.TrainerProfileRepository;
import org.vttish.gymapplication.report.service.TrainerWorkloadService;

@Service
@RequiredArgsConstructor
@Slf4j
@Loggable
public class DefaultTrainerWorkloadService implements TrainerWorkloadService {

  private final TrainerProfileRepository trainerProfileRepository;
  private final TrainerWorkloadMapper trainerWorkloadMapper;

  @Override
  @SuppressWarnings("checkstyle:MissingSwitchDefault")
  public void updateWorkload(UpdateTrainerWorkloadRequestDto request) {
    TrainerProfile profile = trainerProfileRepository.findByUsername(request.username())
        .map(found -> {
          found.syncProfile(request.firstName(), request.lastName(), request.isActive());
          log.debug("Synced existing trainer profile for username={}", request.username());
          return found;
        })
        .orElseGet(() -> {
          log.info("Creating new trainer profile for username={}", request.username());

          return new TrainerProfile(
              request.username(), request.firstName(), request.lastName(), request.isActive()
          );
        });

    switch (request.actionType()) {
      case ADD -> profile.recordTraining(request.trainingDate(), request.trainingDuration());
      case DELETE -> profile.cancelTraining(request.trainingDate(), request.trainingDuration());
    }

    trainerProfileRepository.save(profile);
  }

  @Override
  public TrainerWorkloadResponseDto getWorkload(String username) {
    return trainerProfileRepository.findByUsername(username)
        .map(trainerWorkloadMapper::toTrainerWorkloadResponseDto)
        .orElseThrow(() -> new ResourceNotFoundException(
            "Trainer profile is not found for username: " + username)
        );
  }
}
