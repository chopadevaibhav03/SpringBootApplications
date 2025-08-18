package com.demo;

import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.xml.XmlBeanFactory;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.Resource;

import com.config.MyCOnfiguration;
import com.model.Student;

public class App 
{
    public static void main( String[] args )
    {
    	/*
   
    	ApplicationContext context = new  ClassPathXmlApplicationContext("bean.xml");
    	Student s1 = context.getBean("s1",Student.class);
    	Student s2 = context.getBean("s1",Student.class);
    	Student s3 = context.getBean(Student.class);
    	System.out.println(s1);
    	System.out.println(s2);
    	System.out.println(s3);
    	System.out.println(context.containsBean("s1")); // to check object is present or not.
    	System.out.println(context.isSingleton("s1")); // to check object is singleton or not
    	System.out.println(context.isTypeMatch("s1", Student.class)); // to check type of object
		System.out.println(s1 == s2);
		
		
    */
    	/*
    	Resource r = new ClassPathResource("bean.xml");
    	BeanFactory factory = new XmlBeanFactory(r);
    	Student s1 = factory.getBean(Student.class);
    	System.out.println(s1);
    	*/
    
    	/* "By using set XML Path"
    	ApplicationContext context = new ClassPathXmlApplicationContext("bean.xml");
    	Student s1 = context.getBean(Student.class);
    	System.out.println(s1); 
    	*/
    	
    
    	ApplicationContext context = new AnnotationConfigApplicationContext(MyCOnfiguration.class);
    	Student s1 = context.getBean(Student.class);
    	System.out.println(s1);
    	
    }
}
