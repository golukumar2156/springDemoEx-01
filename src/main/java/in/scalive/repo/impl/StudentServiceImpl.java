package in.scalive.repo.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import in.scalive.model.Student;
import in.scalive.repo.StudentRepopsitory;
import in.scalive.repo.serv.StudentService;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
   private final StudentRepopsitory studentRepopsitory;

	@Override
	public Student findStudent(int roll){
	    Student s=studentRepopsitory.findById(roll).orElseThrow(()->
	    		 new RuntimeException("user not found")
	    		);
		return s;
	}

	@Override
	public Student saveStudent(Student s) {
		return studentRepopsitory.save(s);
	}

	@Override
	public Student updatestudent(Student s,int roll) {
		Student student=studentRepopsitory.findById(roll).orElseThrow(()->
		        new RuntimeException("user not found")
				);
		student.setName(s.getName());
		student.setPer(s.getPer());
		student.setSchool(s.getSchool());
		return studentRepopsitory.save(student);
	}


	@Override
	public String delete(int roll) {
	    Student student = studentRepopsitory.findById(roll)
	        .orElseThrow(() -> new RuntimeException("user not found"));
	    studentRepopsitory.delete(student);
	    return "Student deleted successfully!";
	}
	
	  @Override
	    public List<Student> getStudentsBySchool(String school) {
	        return studentRepopsitory.findBySchoolIgnoreCase(school);
	    }


}
