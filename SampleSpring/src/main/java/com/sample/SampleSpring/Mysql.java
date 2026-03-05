
package com.sample.SampleSpring;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component("Mysql")
//@Primary
public class Mysql implements Database{
	public Mysql() {
		System.out.println("Mysql db called");
	}
	public void getConnection() {
		System.out.println("Mysql connected");
	}
}
