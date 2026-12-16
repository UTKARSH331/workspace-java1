package com.example.demo;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}
	
	public Student inServiceMethod(Student studentReq) {
		
		Student studReq = studentRepository.save(studentReq);
		
		return studReq;
		
	}

}
