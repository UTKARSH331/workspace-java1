package com.example.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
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
		
		System.out.println("starter of the createStudent ");
		Student createdStudent =  studentService.inStudentServiceMethod(student);
		
		//studentService.inStudentServiceMethod(student);
		
		   System.out.println("Exiting Student Controller");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(createdStudent);
		
	}
	
}
