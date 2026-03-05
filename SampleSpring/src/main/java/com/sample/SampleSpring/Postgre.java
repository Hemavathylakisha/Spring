package com.sample.SampleSpring;

import org.springframework.stereotype.Component;

@Component("Postgre")
public class Postgre implements Database{
	public Postgre() {
		System.out.println("Postgre Database called");
	}
	public void getConnection() {
		System.out.println("Postgre connected");
	}
}
