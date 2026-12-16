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
	
	public Student saveInService(Student student) {
		     Student fromRepository    = studentRepository.save(student);
		     
		     return fromRepository;
	}
	
	public Student getStudent(Long Id) {
		Optional<Student> stuOptional = Optional.of(studentRepository.getById(Id));
		
		if(stuOptional.isEmpty()){
			return null;
		}
		return stuOptional.get();
	}
	
	public List<Student> getAllStydent(){
		List<Student> allStudent = studentRepository.findAll();
		return allStudent;
	}
	
	public Student updateStudents(Long Id, Student student2) {
		Optional<Student> updateStudent = Optional.of(studentRepository.getById(Id));
		
		if(updateStudent.isEmpty()) {
			return null;
		}
		
		   Student student1 = updateStudent.get();
		   
		   student1.setAge(student2.getAge());
		   return student1;
	}
	public Boolean deleteStudents(Long Id) {
		Boolean isStudent = studentRepository.existsById(Id);
		
		if(!isStudent) {
			return false;
		}
		  studentRepository.deleteById(Id);
		
		return  true;
	}

}
