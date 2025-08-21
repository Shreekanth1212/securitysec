
package com.shree.controller;

import java.util.ArrayList;

import org.springframework.web.bind.annotation.CrossOrigin;

import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

//@RestController
//
//public class seccntrler {
//
//    private ArrayList<Student> stu = new ArrayList<>();
//
//    // Constructor to add sample data
//    public seccntrler() {
//        stu.add(new Student(1, "Sri"));
//    }
//
//    @GetMapping("/")
//    public String hello() {
//        return "WELCOME ALL";
//    }
//
//    @GetMapping("/stuu")
//    public ArrayList<Student> stunu() {
//        return stu;
//    }
//    public String ss="m";
//    
//    @PostMapping("/st")
//    public Student addStudent(@RequestBody Student student) {
//        stu.add(student);
//		return student;
//       
//    }
//    
//    @GetMapping("/gets")
//    public String getStoredValue() {
//        return ss;
//    }
//    
//    @PostMapping("/getss")
//    public void getStoredValue1(@RequestBody String s) {
//      
//        	ss=s;
//    }
//
//
//
//    
//   @GetMapping("/csrf")
// public CsrfToken gettoken(HttpServletRequest ss) {
//	return   (CsrfToken) ss.getAttribute("_csrf") ;
//    	
  //  }
//}



