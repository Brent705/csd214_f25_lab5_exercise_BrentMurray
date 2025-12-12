package ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.repositories;

import ca.saultcollege.csd214.csd214_f25_lab5_exercise_BrentMurray.entities.BookEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookEntityRepository extends JpaRepository<BookEntity, Long> {
    List<BookEntity> findByAuthor(String author);
    List<BookEntity> findByTitleContaining(String title);
    List<BookEntity> findByPriceGreaterThan(double price);
}