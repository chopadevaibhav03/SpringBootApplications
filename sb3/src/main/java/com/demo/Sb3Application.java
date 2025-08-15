package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.demo.model.Student;
import com.demo.service.StudentService;

@SpringBootApplication
public class Sb3Application {

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(Sb3Application.class, args);
		
		StudentService ss = context.getBean(StudentService.class);
		
		Student s = new Student();
		s.setName("udit");
		s.setCity("lukhnow");
		s.setPercentage(91.22);
		System.out.println(ss.save(s));
	}

}
