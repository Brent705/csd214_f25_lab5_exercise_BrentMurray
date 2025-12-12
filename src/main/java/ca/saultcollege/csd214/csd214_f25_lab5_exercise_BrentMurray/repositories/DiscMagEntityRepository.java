package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.DiscMagEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DiscMagEntityRepository extends JpaRepository<DiscMagEntity, Long> {

}