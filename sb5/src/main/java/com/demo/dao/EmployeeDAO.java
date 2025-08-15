package com.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.model.Employee;

@Repository
public interface EmployeeDAO extends JpaRepository<Employee, Integer> {

	Employee save(Employee e);

	@Query(value = "delete from Employee where id=:a")
	@Modifying
	int deleteById(@Param("a") int id);

	Employee findById(int id);

	List<Employee> findByName(String name);

	List<Employee> findAll();

	List<Employee> findByCompany(String company);

	Employee findByIdAndName(int id, String name);

	List<Employee> findByIdOrName(int id, String name);

	List<Employee> findBySalaryLessThan(double salary);

	List<Employee> findBySalaryBetween(double low, double high);

	@Query(value = "from Employee where salary not between :a and :b")
	List<Employee> findBySalaryNotBetween(@Param("a") double low, @Param("b") double high);

	List<Employee> findByNameContains(String name);

	List<Employee> findByIdIn(List<Integer> id);

	@Query(value = "select name from Employee")
	List<String> findAllNames();

	@Query(value = "select id,name,company,designation,salary from Employee where id like ?1 or name like ?1 or company like ?1 or designation like ?1 or salary like ?1", nativeQuery = true)
	List<Employee> findByAny(String name);
	
	List<Employee> findByDesignation(String designation);
	
	// HQL Query
	@Query(value = "from Employee where designation=:a")
	List<Employee> m1(@Param("a") String designation);
	
	//SQL Query
	@Query(value = "select id,name,company,designation,salary from Employee where designation=?1",nativeQuery = true)
	List<Employee> m2(String designation);

}
