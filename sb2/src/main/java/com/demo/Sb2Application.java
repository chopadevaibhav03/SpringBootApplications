package com.demo;

import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.demo.dao.StudentDAO;
import com.demo.model.Student;
import com.demo.model.StudentRowMapper;

@SpringBootApplication
public class Sb2Application {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(Sb2Application.class, args);
		
		// For Add Student record
		/*
		StudentDAO sd = context.getBean(StudentDAO.class);
		Student s = new Student();
		s.setName("vishu pandit");
		s.setCity("nashik");
		s.setPercentage(100);
		System.out.println(sd.insertStudent(s));
		*/
		
		
		// For deleting Student record.
		/*
		StudentDAO sd = context.getBean(StudentDAO.class);
		Student s = new Student();
		System.out.println(sd.deleteStudentById(3));
		*/
		
		// find student by id
		/*
		StudentDAO sd = context.getBean(StudentDAO.class);
		Student s = new Student();
		System.out.println(sd.findStudentById(23));
		*/
		
		// Find All Records
		/*
		StudentDAO sd = context.getBean(StudentDAO.class);
//		Student s = new Student();
//		System.out.println(sd.findAllStudent());
		List<Student> list = sd.findAllStudent();
		for(Student s:list) {
			System.out.println(s);
		}
		*/
		
		StudentDAO sd = context.getBean(StudentDAO.class);
		Student s = sd.findStudentById(5);
		s.setName("uday");
		System.out.println(sd.updateStudent(s));
		
	}

}
