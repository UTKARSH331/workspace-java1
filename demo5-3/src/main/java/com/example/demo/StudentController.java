package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
public class StudentController {
	
	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}
	
	@PostMapping("/create")
	public ResponseEntity<Student> createStudent(@RequestBody Student student) {
		Student s1 = studentService.createStudents(student);
		
		return  ResponseEntity.status(HttpStatus.CREATED).body(s1);
	}
	
	@GetMapping("/get")
	public ResponseEntity<Student> getStudent(@RequestParam Long id){
		Student s2 = studentService.getStudent(id);
		
		if(s2 == null) {
			return ResponseEntity.notFound().build();
		}
		return ResponseEntity.ok(s2);
	}
	
	@GetMapping("/getAll")
	
	public ResponseEntity<List<Student>> getAllStudent(){
		List<Student> s3 = studentService.getAllStudents();
		
		if(s3.isEmpty()) {
			return null;
		}
		return ResponseEntity.ok(s3);
	}
	
	@PutMapping("/update")
	public ResponseEntity<Student> getUpdate(@RequestParam Long id, @RequestBody Student student){
		
		Student s4 = studentService.getUpdated(id, student);
		
		if(s4 == null) {
			return null;
		}
		return ResponseEntity.ok(s4);
		
	}
	
	@DeleteMapping("deleted")
	public ResponseEntity<String> getDeleted(@RequestParam long id) {
		Boolean s5 = studentService.getDeleted(id);
		
		if(!s5) {
			return null;
		}
		return ResponseEntity.ok("Record deleted");
	}
	

}
