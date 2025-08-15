package com.demo.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.demo.model.Employee;

public interface EmployeeService {
	
	Employee save(Employee e);
	
	int deleteById(int id);

//	Employee findById(int id);
	
	Employee findById(int id);
	
	List<Employee> findByName(String name);
	
	List<Employee> findAll();
	
	List<Employee> findByCompany(String company);
	
	Employee findByIdAndName(int id, String name);
	
	List<Employee> findByIdOrName(int id, String name);
	
	List<Employee> findBySalaryLessThan(double salary);
	
	List<Employee> findBySalaryBetween(double low,double high);
	
	List<Employee> findBySalaryNotBetween(double low, double high);
	
	List<Employee> findByNameContains(String name);
	
	List<Employee> findByIdIn(List<Integer> id);
	
	List<String> findAllNames();
	
	List<Employee> findByAny(String name);
	
	List<Employee> findByDesignation(String designation);
	
	List<Employee> m1(@Param("a") String designation);
	
	List<Employee> m2(String designation);
}

