package com.sample.SampleSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class One {
	@Autowired  //field injection
	public Two two;
	
	//Default constructor called for setter method injection
	public One() {
		System.out.println("First class default constructor called ");
	}
	
//	@Autowired //constructor injection
//	public One(Two two) {
//		System.out.println("First class object is created on Constructor injection");
//		this.two=two;
//	}
	
//	@Autowired //setter injection
//	public void setTwo(Two two) {
//		System.out.println("Setter injection called in two object reference");
//		this.two=two;
//	}
	
	public void start() {
		System.out.println("First class started");
		two.getConnection();
	}
}
