package com.shree.controller;

public class Student {
	
	
	private int studentid;
	private String name;
	public Student() {} 
	public int getStudentid() {
		return studentid;
	}
	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Student(int studentid, String name) {
		
		this.studentid = studentid;
		this.name = name;
	}

	

}
