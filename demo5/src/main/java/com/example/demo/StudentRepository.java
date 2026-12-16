package com.example.demo;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

@Component
@Repository
public class StudentRepository {
	
	/**
	 * @param stuResp
	 * @return
	 */
	public Student saveStudent(Student stuResp) {
		
		System.out.println("inside Student Repository");
		
		Student s1 = new Student();
		System.out.println("outside Student Repository");
		
		s1.setAge(12);
		s1.setEmailno("132Utk");
		s1.setId(1);
		s1.setName("UTK");
		s1.setRollno(213);
		s1.setSubject("Math");
		return s1;
		
	}

}
