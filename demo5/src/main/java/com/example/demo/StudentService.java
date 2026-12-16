package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}
	
	public Student inStudentServiceMethod(Student stuRep) {
		 System.out.println("Inside Student Service");
		//System.out.println("inStudentServiceMethod().........");
		 
		 Student studentResp = studentRepository.saveStudent(stuRep);
		
		 System.out.println("outSide Student Service");
		 return studentResp;
	}

}
