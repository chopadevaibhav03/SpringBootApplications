package com.demo.service;

import java.util.List;

import org.springframework.data.repository.query.Param;

import com.demo.model.Employee;

public interface EmployeeService {

	List<Employee>findAll();
	
	Employee findById(int id);
	
	List<Employee> findByIdLessThan(int id);
	
	List<Employee> findByIdBetween(int low,int high);
	
	Employee findByIdAndName(int id,String name);
	
	List<Employee> findByIdOrName(int id,String name);
	
	List<Employee> findByIdIn(List<Integer> list);
	
	List<Employee> findByNotIdBetween(int low,int high);
	
	List<Employee> findByNameContains(String name);
	
	List<Employee> findByCompanyContains(String company);
	
	List<Employee> findByDesignation(String designation);
	
	List<Employee> findByAny(String name);
	
	int deleteById(@Param("a") int id);
	
	Employee save(Employee e);
}
