package com.demo.model;

import org.springframework.stereotype.Component;

@Component
public class Student {

	private int id;
	private String name;
	private String city;
	private double percentage;
	
	public void setId(int id) {
		this.id = id;
	}
	public int getId() {
		return id;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getname() {
		return name;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getCity() {
		return city;
	}
	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}
	public double getPercentage() {
		return percentage;
	}
	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + ", percentage=" + percentage + "]";
	}
	
	
}
