package in.scalive.repo.serv;

import java.util.List;

import in.scalive.model.Student;

public interface StudentService {
	Student findStudent(int roll);
	Student saveStudent(Student s);
	Student updatestudent(Student s,int roll);
	String delete(int roll);
	List<Student> getStudentsBySchool(String school);
}
