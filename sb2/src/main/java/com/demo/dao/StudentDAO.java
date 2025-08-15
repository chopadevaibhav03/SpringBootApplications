package com.demo.dao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.demo.model.Student;
import com.demo.model.StudentRowMapper;

@Repository
public class StudentDAO {
	
	@Autowired
	private JdbcTemplate j;
	
	
	// for adding new record
	public int insertStudent(Student s) {
		String sql = "insert into Student(name,city,percentage)values(?,?,?)";
		return j.update(sql, new Object[] {s.getName(),s.getCity(),s.getPercentage()});
		
	}
	
	
	// for deleting records.
	public int deleteStudentById(int id) {
		String sql = "delete from Student where id=?";
		return j.update(sql,id);
	}
	
	
	// for find record using id
	public Student findStudentById(int id) {
		String sql = "select id,name,city,percentage from Student where id=?";
		List<Student> list  = j.query(sql,new StudentRowMapper(), id);
		return (!list.isEmpty())?list.get(0):null;
		
	}
	
	public List<Student> findAllStudent() {
		String sql = "select id,name,city,percentage from Student";
		return j.query(sql, new StudentRowMapper());
		
	}
	
	public int updateStudent(Student s) {
	    String sql = "UPDATE Student SET name = ?, city = ?, percentage = ? WHERE id = ?";
	    return j.update(sql, s.getName(), s.getCity(), s.getPercentage(), s.getId());
	}

	

}
