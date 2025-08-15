package com.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.StudentDAO;
import com.demo.model.Student;

import jakarta.transaction.Transactional;

@Service
@Transactional
public class StudentServiceImpl  implements StudentService{

	@Autowired
	private StudentDAO sd;

	@Override
	public Student save(Student s) {
		return sd.save(s);
	}
}
