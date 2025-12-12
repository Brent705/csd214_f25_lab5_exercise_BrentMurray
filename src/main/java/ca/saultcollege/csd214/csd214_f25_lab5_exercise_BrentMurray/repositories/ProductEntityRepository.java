package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductEntityRepository extends JpaRepository<ProductEntity, Long> {

}