package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.model.Student;

@Configuration
public class MyCOnfiguration {

//	public MyCOnfiguration() {
//		System.out.println("We are in Myconfig..");
//	}
	
//	@Bean
//	public void m1() {
//		System.out.println("Hello myConfig..");
//	}
	
	@Bean
	public Student m1() {
		Student s1 = new Student();
		s1.setId(10);
		s1.setName("John");
		return s1;
	}
}
