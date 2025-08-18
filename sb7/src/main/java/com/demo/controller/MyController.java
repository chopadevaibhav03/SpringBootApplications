package com.demo.controller;

import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.Sb7Application;
import com.demo.model.Student;

@RestController

public class MyController {

    private final Sb7Application sb7Application;

    MyController(Sb7Application sb7Application) {
        this.sb7Application = sb7Application;
    }

    @GetMapping(value = "/")    
	public int m1() {
		return 105986;
    }
    
    @GetMapping(value = "/request2")
    public int m2(int a){
    		return a;
    }
    
    @GetMapping(value = "/request3")
    public double m3(double n) {
    		return n;
    }
    
    @GetMapping(value = "/request4")
    public float m4(float marks) {
    		return marks;
    }
    
    
    // To check is the value is Integer or not....
    @GetMapping(value = "/request5")
    public boolean m5(@RequestParam String value) {
    		try {
    			Integer.parseInt(value);
    			return true;
    		}catch(NumberFormatException e) {
    			return false;
    		}
    }
        
    @GetMapping(value = "/name")
    public String m6(String name) {
    		return name;
    }
    
    
    // If we used same name variable then we don't need to use @RequestParam annotation.
    // IT is an OPTIONAL thing...
    @GetMapping(value = "/request6")
    public int m7(@RequestParam("a") int b) {
    		return b;
    }
    
    @GetMapping(value = "/request7")
    public int m8(int a,int b) {
    		return a+b;
    }
    
    // Concatination.
    @GetMapping(value = "/request8")
    public String m9(int a,String s1) {
    		return a+s1;
    }
    
    
    /*URI 
     * - @PathVariable is mandatory  
     * - Following are the examples for URI using @PathVariable 
     * */
    
    @GetMapping(value = "/request9/{a}")
    public int m10(@PathVariable int a) {
    	return a; // a*2, a/10,a+26,a-68 .... we can do anything here which will reflect on the web page.
    }
    
    // name of variables is change then use following syntax..
    @GetMapping(value = "/request10/{a}")
    public int m11(@PathVariable("a") int a) {
    	return a;
    }
    
    @GetMapping(value = "/request11/{a}/{b}")
    public int m12(@PathVariable int a,@PathVariable int b) {
    		return a+b;
    }
    
//     To return an Array
//    localhost:8084/requestForArray?arr=1,2,3,4,5,6,7,8,9,0
    @GetMapping(value = "/requestForArray")
    public int[] m13(int arr[]) {
    		return arr;
    }
    
//    localhost:8084/request100?b=1,2,3,4,5,6,7,8,9,0
    @GetMapping(value = "/request100")
    public int[] array(@RequestParam("b") int a[]) {
    		return a;
    }
    
    /* Array Object
     * through JSON format
     * */
    
    @GetMapping(value = "/requestForArrayObject")
    public int[] arrayObject(@RequestBody int arr[]) {
    		return arr;
    }
    
    // MAPPING ON NON PRIMITIVES 
    @GetMapping(value = "/requestForStudent")
    public Student student(@RequestBody Student s) {
		return s;
	}
    
    // LIST OF STUDENT
    @GetMapping(value = "/requestForStudentList")
    public List<Student> listOfStudents(@RequestBody List<Student> list){
    		return list;
    }
    
    //MAP 
    @GetMapping(value = "/requestForStudentMap")
    public Map<String,Object> studentInfo(@RequestBody Map<String,Object> map){
    		return map;
    }
}
