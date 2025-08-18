package com.demo.controller;

import com.demo.Sb6Application;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

@Controller
public class MyController {
	
	@RequestMapping(value = "/" ,method = RequestMethod.GET)
	public void m1() {
		System.out.println("We are calling m1() method");
		
	}
}
