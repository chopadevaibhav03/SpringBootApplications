package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.EmployeeDAO;
import com.demo.model.Employee;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {
	
	@Autowired
	private EmployeeDAO ed;

	@Override
	public Employee save(Employee e) {

		return ed.save(e);
	}

	@Override
	public int deleteById(int id) {
		
		return ed.deleteById(id);
	}

	@Override
	public Employee findById(int id) {
		return ed.findById(id);
	}
//	@Override
//	public Employee findById(int id) {
//		
//		return ed.findById(id).get();
//	}
	
	@Override
	public List<Employee> findByName(String name) {
			return ed.findByName(name);
	}

	@Override
	public List<Employee> findAll() {
		return ed.findAll();
	}

	@Override
	public List<Employee> findByCompany(String company) {
		return ed.findByCompany(company);
	}

	@Override
	public Employee findByIdAndName(int id, String name) {
		return ed.findByIdAndName(id, name);
	}

	@Override
	public List<Employee> findByIdOrName(int id, String name) {
		return ed.findByIdOrName(id, name);
		 
	}

	@Override
	public List<Employee> findBySalaryLessThan(double salary) {
		return ed.findBySalaryLessThan(salary);
	}

	@Override
	public List<Employee> findBySalaryBetween(double low, double high) {
		return ed.findBySalaryBetween(low, high);
	}

	@Override
	public List<Employee> findBySalaryNotBetween(double low, double high) {
		return ed.findBySalaryNotBetween(low, high);
	}

	@Override
	public List<Employee> findByNameContains(String name) {
		return ed.findByNameContains(name);
	}

	@Override
	public List<Employee> findByIdIn(List<Integer> id) {
		return ed.findByIdIn(id);
	}

	@Override
	public List<String> findAllNames() {
		return ed.findAllNames();
	}

	@Override
	public List<Employee> findByAny(String name) {
		return ed.findByAny(name);
	}

	@Override
	public List<Employee> findByDesignation(String designation) {
		return ed.findByDesignation(designation);
	}

	@Override
	public List<Employee> m1(String designation) {
		return ed.m1(designation);
	}

	@Override
	public List<Employee> m2(String designation) {
		return ed.m2(designation);
	}
}


