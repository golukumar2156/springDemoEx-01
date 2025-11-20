package in.scalive.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import in.scalive.model.Student;
import in.scalive.repo.impl.StudentServiceImpl;
import lombok.RequiredArgsConstructor;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/student")
@RequiredArgsConstructor
public class STudentController {
     private final StudentServiceImpl studentServiceImpl;
     
     @GetMapping("/{roll}")
     public ResponseEntity<Student> findStud(@PathVariable int roll) {
    	 Student student=studentServiceImpl.findStudent(roll);
    	 return ResponseEntity.ok(student);
     }
     
     @PostMapping("/saved")
     public ResponseEntity<Student> createStude(@RequestBody Student s){
    	 Student savedStudent=studentServiceImpl.saveStudent(s);
    	 return new ResponseEntity<>(savedStudent,HttpStatus.CREATED);
     }
     
     @PutMapping("/update/{roll}")
     public ResponseEntity<Student> updateStuden(@RequestBody Student s, @PathVariable int roll){
    	  Student student=studentServiceImpl.updatestudent(s, roll);
    	  return ResponseEntity.ok(student);
     }
     
     @DeleteMapping("/delete/{roll}")
     public ResponseEntity<String> deleteStudent(@PathVariable int roll) {
        String string= studentServiceImpl.delete(roll);
         return ResponseEntity.ok(string);
     }
     @GetMapping("/school/{name}")
     public List<Student> getBySchool(@PathVariable String name){
         return studentServiceImpl.getStudentsBySchool(name);
     }

     
     
}
