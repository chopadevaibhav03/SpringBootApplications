package com.demo;
import java.util.ArrayList;
import java.util.List;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.demo.dao.EmployeeDAO;
import com.demo.model.Employee;
import com.demo.service.EmployeeService;
import com.demo.service.EmployeeServiceImpl;

import ch.qos.logback.core.recovery.ResilientSyslogOutputStream;

@SpringBootApplication
public class Sb5Application {

    private final EmployeeServiceImpl employeeServiceImpl;

    private final EmployeeDAO employeeDAO;

    Sb5Application(EmployeeDAO employeeDAO, EmployeeServiceImpl employeeServiceImpl) {
        this.employeeDAO = employeeDAO;
        this.employeeServiceImpl = employeeServiceImpl;
    }

	public static void main(String[] args) {
		ApplicationContext context =  SpringApplication.run(Sb5Application.class, args);
		
		EmployeeService es = context.getBean(EmployeeService.class);
		
//		Employee e = new Employee();
//		
//		e.setName("Santosh pawar");
//		e.setCompany("FIS");
//		e.setDesignation("Network Engineer");
//		e.setSalary(42000);
//		
//		System.out.println(es.save(e));
		
		
//		System.out.println(es.deleteById(2));
		
//		Employee e = es.findById(3);
//		System.out.println(e);
		
//		List<Employee> list = es.findByName("Santosh pawar");
//		for(Employee e:list) {
//			System.out.println(e);
//		}
		
		
		
//		Random r = new Random();
//		
//		String company[] = {
//				"Google",
//	            "Microsoft",
//	            "Amazon",
//	            "Apple",
//	            "Meta",
//	            "Tesla",
//	            "IBM",
//	            "Oracle",
//	            "Infosys",
//	            "TCS",
//	            "Wipro",
//	            "HCL Technologies",
//	            "Capgemini",
//	            "Accenture",
//	            "Cognizant",
//	            "Tech Mahindra",
//	            "LTI Mindtree",
//	            "Persistent Systems",
//	            "Zoho",
//	            "Flipkart",
//	            "Swiggy",
//	            "Zomato",
//	            "Paytm",
//	            "PhonePe",
//	            "Razorpay",
//	            "Freshworks",
//	            "Adobe",
//	            "Salesforce",
//	            "Intel",
//	            "Samsung",
//	            "NVIDIA",
//	            "Dell",
//	            "HP",
//	            "Qualcomm",
//	            "SAP",
//	            "VMware",
//	            "Cisco",
//	            "Spotify",
//	            "Uber",
//	            "Airbnb",
//	            "Netflix",
//	            "Dropbox"
//	
//		};
//		
//		String designation[] = {
//				  "Software Engineer",
//				    "Software Developer",
//				    "Backend Developer",
//				    "Frontend Developer",
//				    "Full Stack Developer",
//				    "Java Developer",
//				    "Data Analyst",
//				    "Data Scientist",
//				    "Machine Learning Engineer",
//				    "DevOps Engineer",
//				    "Site Reliability Engineer (SRE)",
//				    "QA Engineer",
//				    "Test Engineer",
//				    "Cloud Engineer",
//				    "Security Engineer",
//				    "Product Manager",
//				    "Project Manager",
//				    "Technical Lead",
//				    "Solution Architect",
//				    "Business Analyst",
//				    "UI/UX Designer",
//				    "Mobile App Developer",
//				    "System Administrator",
//				    "Technical Support Engineer",
//				    "Intern / Graduate Trainee"	
//		};
//		
//		for(int i=0;i<=5000;i++) {
//			Employee e = new Employee();
//			e.setCompany(company[r.nextInt(company.length)]);
//			e.setDesignation(designation[r.nextInt(designation.length)]);
//			
//			StringBuilder name = new StringBuilder();
//			for(int j=0;j<15;j++) {
//				name.append((char)(r.nextInt(26)+65));
//			}
//			
//			e.setName(name.toString());
//			e.setSalary(r.nextDouble()*100000);
//			es.save(e);
//		}
		
//			List<Employee> list = es.findAll();
//			for(Employee e:list)
//				System.out.println(e);
			
//			List<Employee> list = es.findByCompany("google");
//			for (Employee e : list)
//				System.out.println(e);
		
//		Employee e = es.findByIdAndName(979, null);
//		System.out.println(e);
		
		
//		List<Employee> list =  es.findByIdOrName(100,"DYUNIGTQGDXNRUT");
//		for(Employee e : list)
//			System.out.println(e);
		
		
//		List<Employee> list = es.findBySalaryLessThan(1000);	
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Employee> list = es.findBySalaryBetween(100, 500);
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Employee> list = es.findBySalaryNotBetween(5000, 90000);
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Employee> list = es.findByNameContains("VAI");
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Integer> id = new ArrayList<>();
//		id.add(102);
//		id.add(10);
//		id.add(97);
//		id.add(1000);
//		id.add(120);
//		
//		id.add(102);
//		id.add(10);
//		id.add(97);
//		id.add(1000);
//		id.add(120);
//		List<Employee> list = es.findByIdIn(id);
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<String> list = es.findAllNames();
//		for(String s:list)
//			System.out.println(s);
		
//		List<Employee> list = es.findByAny("tcs");
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Employee> list = es.findByDesignation("Security Engineer");
//		for(Employee e:list)
//			System.out.println(e);
		
//		List<Employee> list = es.m1("Java developer");
//		for(Employee e:list)
//			System.out.println(e);
		
		List<Employee> list = es.m2("Java developer");
		for(Employee e:list)
			System.out.println(e);
		
	}
}
