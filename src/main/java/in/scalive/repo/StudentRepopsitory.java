package in.scalive.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.model.Student;

public interface StudentRepopsitory extends JpaRepository<Student,Integer> {

}
