package com.example.demo;


import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class StudentService {
	
	private StudentRepository studentRepository;

	public StudentService(StudentRepository studentRepository) {
		super();
		this.studentRepository = studentRepository;
	}
	
	public Student createStudents(Student student) {
		
		Student s1  = studentRepository.save(student);
		
		return s1;
		
	}
	public Student getStudent(Long id) {
		Optional<Student> s2 = studentRepository.findById(id);
		
	  if(s2.isEmpty()) {
		  return null;
	  }
		
		return s2.get();
	}
	
	public List<Student> getAllStudents(){
		List<Student> s22 = studentRepository.findAll();
		
		return s22;
	}
	
	public Student getUpdated(long id, Student student) {
		
		Optional<Student> s23 = studentRepository.findById(id);
		
		if(s23.isEmpty()) {
			return null;
		}
		
		Student s21 = s23.get();
		
		s21.setAge(student.getAge());
		s21.setEmail(student.getEmail());
		
		return studentRepository.save(s21);
		
	}
	
	public Boolean getDeleted(Long id) {
		Boolean s33 = studentRepository.existsById(id);
		
		if(!s33) {
			return false;
		}
		studentRepository.deleteById(id);
		
		return true;c
		
		
		
	}

}
