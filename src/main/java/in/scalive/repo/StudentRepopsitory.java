package in.scalive.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.scalive.model.Student;

public interface StudentRepopsitory extends JpaRepository<Student,Integer> {
	   List<Student> findBySchoolIgnoreCase(String school);
}
