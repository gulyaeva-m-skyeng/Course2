package pro.skyjava.course2.examinerservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.skyjava.course2.examinerservice.domain.Faculty;

import java.util.Collection;

public interface FacultyRepository extends JpaRepository<Faculty, Long> {

    Collection<Faculty> findByColor(String color);
}
