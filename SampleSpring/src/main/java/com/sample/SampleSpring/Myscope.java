package com.sample.SampleSpring;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("singleton")  //default scope - only one obj and refers same memory
//@Scope("prototype") // multiple instances create, new memory allocations
public class Myscope {
	 	public Myscope() {
	        System.out.println("Singleton Scope Created");
	    }
		public void show() {
	        System.out.println("Singleton Scope Method Called");
	    }
    
//	 	public Myscope() {
//	        System.out.println("Prototype Scope Created");
//	    }
//	 
//	    
//	    public void show() {
//	        System.out.println("Prototype Scope Method Called");
//	    }

	   
}
