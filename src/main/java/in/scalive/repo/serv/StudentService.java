package in.scalive.repo.serv;

import in.scalive.model.Student;

public interface StudentService {
	Student findStudent(int roll);
	Student saveStudent(Student s);
	Student updatestudent(Student s,int roll);
	String delete(int roll);

}
