package com.AlienTableDB;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import jakarta.persistence.Cacheable;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
//@Cacheable
//@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)
public class Alien {
	
	@Id
	private int aId;
	private String aName;
	private String Color;
	
//	Constructors
	public Alien() {
		
	}
	public Alien(int aId, String aName, String color) {
		
		this.aId = aId;
		this.aName = aName;
		this.Color = color;
	}
	
//	Getters And Setters
	public int getaId() {
		return aId;
	}
	public void setaId(int aId) {
		this.aId = aId;
	}
	public String getaName() {
		return aName;
	}
	public void setaName(String aName) {
		this.aName = aName;
	}
	public String getColor() {
		return Color;
	}
	public void setColor(String color) {
		Color = color;
	}
	
//	Too String
	@Override
	public String toString() {
		return "Alien [aId=" + aId + ", aName=" + aName + ", Color=" + Color + "]";
	}
	

}
