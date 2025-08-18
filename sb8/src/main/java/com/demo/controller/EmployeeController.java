package com.demo.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.demo.model.Employee;
import com.demo.service.EmployeeService;

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeService es;
	
	/* THIS IS DEFAULT MAPPING */
	@GetMapping("/")
	public List<Employee> listOfEmployee() {
		return es.findAll();
	}
	
	/* ALL THE DATA SHOW ON HOMEPAGE LIKE E-COM WEBSITE WITH MULTIPLE LISTS,
	 * DIFFRENT TYPES OF PRODUCT MAPPED IN THE LIST ....*/
	@GetMapping("/homepage")
	public Map<String,List> m1(){
		Map<String,List> map = new HashMap<>();
		map.put("listofAAA",es.findByAny("AAA"));
		map.put("listofBBB", es.findByAny("BBB"));
		map.put("listof10to20", es.findByIdBetween(10,20));
		map.put("listofGoogle", es.findByCompanyContains("Google"));
		map.put("listofJavDeveloper", es.findByDesignation("Java Developer"));
		
		return map;
	}
	
	/*
	@GetMapping(value = "/id")
	public Employee findId() {
		return es.findById(100);
	}
	 */
	@GetMapping(value = "/request1/{id}")
	public Employee findId(@PathVariable int id) {
		return es.findById(id);
	}
	
	@GetMapping("/request2/{id}")
	public List<Employee> idLessThan(@PathVariable int id){
		return es.findByIdLessThan(id);
	}
	
	@GetMapping("/request3/{low}/{high}")
	public List<Employee> idBetween(@PathVariable int low,@PathVariable int high){
		return es.findByIdBetween(low,high);
	}
	
	@GetMapping("/request4/{id}/{name}")
	public Employee idAndName(@PathVariable int id, @PathVariable String name){
		return es.findByIdAndName(id, name);
	}
	
	@GetMapping("/request5/{id}/{name}")
	public List<Employee> idOrName(@PathVariable int id, @PathVariable String name){
		return es.findByIdOrName(id, name);
	}
	
	@GetMapping("/request6/{low}/{high}")
	public List<Employee> idNotBetween(@PathVariable int low,@PathVariable int high){
		return es.findByNotIdBetween(low, high);
	}
	
	@GetMapping("/request7/{name}")
	public List<Employee> nameContains(@PathVariable String name){
		return es.findByNameContains(name);
	}
	
	@GetMapping("/request8/{company}")
	public List<Employee> nameByCompany(@PathVariable String company){
		return es.findByCompanyContains(company);
	}
	
	@GetMapping("/request9/{designation}")
	public List<Employee> employeeByDesignation(@PathVariable String designation){
		return es.findByDesignation(designation);
	}
	
	@GetMapping("/request10")
	public List<Employee> idIn(@RequestBody List<Integer> list){
		return es.findByIdIn(list);
	}
	
	@GetMapping("/request11/{name}")
	public List<Employee> findAny(@PathVariable String name){
		return es.findByAny(name);
	}
	
	
	// .......API FOR DELTE MAPPING......
	
	@DeleteMapping("/request12/{id}")
	public int delete(@PathVariable int id) {
		return es.deleteById(id);
	}
	
	//....API FOR INSERT AMPPING....
	@PostMapping("request13")
	public Employee saveEmployee(@RequestBody Employee e) {
		return es.save(e);
	}
	
	// .... API FOR UPDATE RECORDS...
	@PutMapping("request14")
	public Employee updateEmployee(@RequestBody Employee e) {
		return es.save(e);
	}
	
}
