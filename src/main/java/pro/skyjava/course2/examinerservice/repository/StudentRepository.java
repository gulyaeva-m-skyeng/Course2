package pro.skyjava.course2.examinerservice.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.skyjava.course2.examinerservice.domain.Student;

import java.util.Collection;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Collection<Student> findByAge(int age);
}
