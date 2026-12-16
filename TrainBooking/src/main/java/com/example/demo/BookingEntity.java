package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "train_booking")
public class BookingEntity {
	
	@Id
	@GeneratedValue (strategy =  GenerationType.IDENTITY)
	private int bookingId;
	
	private String fromstn;
	private String tostn;
	private String doj;
	private long pnr;
	private int age;
	private String gender;
	
	public int getBookingId() {
		return bookingId;
	}
	public void setBookingId(int bookingId) {
		this.bookingId = bookingId;
	}
	public String getFromstn() {
		return fromstn;
	}
	public void setFromstn(String fromstn) {
		this.fromstn = fromstn;
	}
	public String getTostn() {
		return tostn;
	}
	public void setTostn(String tostn) {
		this.tostn = tostn;
	}
	public String getDoj() {
		return doj;
	}
	public void setDoj(String doj) {
		this.doj = doj;
	}
	public long getPnr() {
		return pnr;
	}
	public long setPnr(long pnr) {
		return this.pnr = pnr;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	
	
	

}
