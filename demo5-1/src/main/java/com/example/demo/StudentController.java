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
	
	@PostMapping("/create")
	public ResponseEntity<Student> createStudents( @RequestBody Student student) {
		
		System.out.println("inside the controller");
		
		Student studServ = studentService.inServiceMethod(student);
		
		System.out.println("outside the controller");
		
		return ResponseEntity.status(HttpStatus.CREATED).body(studServ);
		
	}

}
