package com.sample.SampleSpring;

import org.springframework.stereotype.Component;

@Component
public class Two {
	public Two() {
		System.out.println("Second class default constuctor called");
	}
	public void getConnection() {
		System.out.println("Second class method Connection");
	}
}
