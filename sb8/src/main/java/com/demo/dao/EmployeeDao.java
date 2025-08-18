package com.demo.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.demo.model.Employee;

@Repository
public interface EmployeeDao extends JpaRepository<Employee, Integer>{
	
	List<Employee>findAll();
	
	Employee findById(int id);
	
	List<Employee> findByIdLessThan(int id);
	
	List<Employee> findByIdBetween(int low,int high);
	
	Employee findByIdAndName(int id,String name);
	
	List<Employee> findByIdOrName(int id,String name);
	
	@Query(value = "from Employee where id not between  :a and :b")
	List<Employee> findByNotIdBetween(@Param("a") int low,@Param("b") int high);
	
	List<Employee> findByNameContains(String name);
	
	List<Employee> findByCompanyContains(String company);
	
	List<Employee> findByDesignation(String designation);
	
	List<Employee> findByIdIn(List<Integer> list);
	
	@Query(
			  value = "select * from Employee " +
			          "where cast(id as char) like concat('%', ?1, '%') " +
			          "or name like concat('%', ?1, '%') " +
			          "or company like concat('%', ?1, '%') " +
			          "or designation like concat('%', ?1, '%') " +
			          "or cast(salary as char) like concat('%', ?1, '%')",
			  nativeQuery = true
			)
			List<Employee> findByAny(String name);
	
	// ......DELETE QUERY OPERATION........./
	@Query(value = "delete from Employee where id=:a")
	@Modifying
	int deleteById(@Param("a") int id);
	
	//.....INSERT......
	Employee save(Employee e);//insert,update

}
