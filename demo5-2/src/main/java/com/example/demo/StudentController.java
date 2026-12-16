package com.example.demo;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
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
@RequestMapping("/api/student")
public class StudentController {
	
	private StudentService studentService;

	public StudentController(StudentService studentService) {
		super();
		this.studentService = studentService;
	}
	          @PostMapping("/create")
             public ResponseEntity<Student> createStudentDetails(@RequestBody Student student) {
	        	Student RespStud  = studentService.saveInService(student);
	        	
	        	return ResponseEntity.status(HttpStatus.CREATED).body(RespStud);
	          }
	          
	   
	          
	          @GetMapping("/get")
	          public ResponseEntity<Student> getStudentDetails(@RequestParam long Id){
	        	  
	        	  Student studResp = studentService.getStudent(Id);
	        	  
	        	  if(studResp == null) {
	        		  ResponseEntity.notFound().build();
	        	  }
	        	  return ResponseEntity.ok(studResp);
	        	  
	          }
	          
	          @GetMapping("/getAll")
	          public ResponseEntity<List<Student>> getAllStudents(){
	        	  
	        	  List<Student> studenList = studentService.getAllStydent();
	        	  
	        	  if(studenList.isEmpty()) {
	        		  ResponseEntity.notFound().build();
	        	  }
	        	  	return ResponseEntity.ok(studenList);
	          }
	          @PutMapping("/updateStudents")
	          public ResponseEntity<Student> updatesStudents(@RequestParam Long Id , @RequestBody Student student){
	        	  Student studentupdate = studentService.updateStudents(Id, student);
	        	  
	        	  if(studentupdate == null) {
	        		  ResponseEntity.notFound().build();
	        	  }
	        	  return ResponseEntity.ok(studentupdate);
	          }
	          @DeleteMapping("/deleteStudent")
	          public ResponseEntity<String> deleteStudent(@RequestParam Long Id){
	        	  Boolean deleteStudent = studentService.deleteStudents(Id);
	        	  
	        	  if(!deleteStudent) {
	        		  ResponseEntity.notFound().build();
	        	  }
	        	  return ResponseEntity.ok("properly deleted");
	          }
	
}
