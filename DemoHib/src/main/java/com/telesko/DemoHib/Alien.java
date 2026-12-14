package com.telesko.DemoHib;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Alien {

	
	
	private String clour;
	@Id
	private int alienId;
	public String getClour() {
		return clour;
	}
	public void setClour(String clour) {
		this.clour = clour;
	}
	public int getAlienId() {
		return alienId;
	}
	public void setAlienId(int alienId) {
		this.alienId = alienId;
	}
	
	
}
