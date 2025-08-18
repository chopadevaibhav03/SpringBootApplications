package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.dao.EmployeeDao;
import com.demo.model.Employee;


@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

	@Autowired
	private EmployeeDao ed;

	@Override
	public List<Employee> findAll() {
		return ed.findAll();
	}

	@Override
	public Employee findById(int id) {
		return ed.findById(id);
	}

	@Override
	public List<Employee> findByIdLessThan(int id) {
		return ed.findByIdLessThan(id);
	}

	@Override
	public List<Employee> findByIdBetween(int low, int high) {
		return ed.findByIdBetween(low, high);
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
	public List<Employee> findByNotIdBetween(int low, int high) {
		return ed.findByNotIdBetween(low, high);
	}

	@Override
	public List<Employee> findByNameContains(String name) {
		return ed.findByNameContains(name);
	}

	@Override
	public List<Employee> findByCompanyContains(String company) {
		return ed.findByCompanyContains(company);
	}

	@Override
	public List<Employee> findByDesignation(String designation) {
		return ed.findByDesignation(designation);
	}

	@Override
	public List<Employee> findByIdIn(List<Integer> list) {
		return ed.findByIdIn(list);
	}

	@Override
	public List<Employee> findByAny(String name) {
		return ed.findByAny(name);
	}

	@Override
	public int deleteById(int id) {
		return ed.deleteById(id);
	}

	@Override
	public Employee save(Employee e) {
		return ed.save(e);
	}	
}
