package org.vttish.gymapplication.report.repository;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import org.vttish.gymapplication.report.entity.TrainerProfile;

@Repository
public interface TrainerProfileRepository extends MongoRepository<TrainerProfile, String> {

  Optional<TrainerProfile> findByUsername(String username);
}
