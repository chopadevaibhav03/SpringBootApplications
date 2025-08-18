package com.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Student {

	private int id;
	private String name;
	private String city;
	private double percentage;
//	private Address[] addresses;	
//	private int[] marks;
//	private List<Integer> marks = new ArrayList();
//	private List<String> addresses = new ArrayList<String>();
//	private Set<Integer> marks = new HashSet();
	
	private Map<String , Collection> details = new HashMap<>();
	
	
	
	
	
	
	
//	private Address address;

//	public Address getAddress() {
//		return address;
//	}

//	public void setAddress(Address address) {
//		this.address = address;
//	}

//	public Address[] getAddresses() {
//		return addresses;
//	}
//
//	public void setAddresses(Address[] addresses) {
//		this.addresses = addresses;
//	}

	public Map<String, Collection> getDetails() {
		return details;
	}

	public void setDetails(Map<String, Collection> details) {
		this.details = details;
	}

//	public void setMarks(Set<Integer> marks) {
//		this.marks = marks;
//	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", city=" + city + ", percentage=" + percentage + ", details="
				+ details + "]";
	}

//	public void setMarks(int[] marks) {
//		this.marks = marks;
//	}
//	public int[] getMarks() {
//		return marks;
//	}
	
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public double getPercentage() {
		return percentage;
	}

	public void setPercentage(double percentage) {
		this.percentage = percentage;
	}

//	public Student(int id, String name, String city, double percentage) {
//		super();
//		this.id = id;
//		this.name = name;
//		this.city = city;
//		this.percentage = percentage;
//	}
//
//	public Student() {
//		super();
//	}


}
