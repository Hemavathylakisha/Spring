package com.sample.SampleSpring;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;

@Configuration
@ComponentScan("com.sample.SampleSpring")
public class BeanConfig {
	
	//Java based configuration only use bean declaration 
//	@Bean  //constructor injection
//	public One getOne(Two two) {
//		return new One(two);
//	} 
	
//	@Bean
//	public Two getTwo() {
//		return new Two();
//	}
//	
//	@Bean //setter injection
//	public One getOne() {
//		One one=new One(); //create object for instance class
//		one.setTwo(getTwo()); //dependency setter injection
//		return one;
//	}
	
//	@Bean
//	    public Database database() {
//	        return new Mysql();  // Choose implementation here
//		 //return new Postgre();
//	    }
//	 
//	@Bean
//	public Starter getStarter(Database db) {
//		return new Starter(db);
//	}
//	 @Bean
//	 public Postgre postgre()
//	 {
//		 return new Postgre();
//	 }
//	 
//	 @Bean
//	 @Primary
//	 public Mysql mysql()
//	 {
//		 return new Mysql();
//	 }
//	@Bean
//	public Starter getStarter(Database db) {
//		Starter ob=new Starter();
//		ob.setDb(db);
//		return ob;
//	}
}
