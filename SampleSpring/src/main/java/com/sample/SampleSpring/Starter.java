package com.sample.SampleSpring;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;


//we use @primary for dependency injection on each classess top either utilize @Qualifier 
// in dependency on interface reference

@Component
public class Starter {
	public Database db;
	
	@Autowired
	public Starter(@Qualifier("Postgre") Database db) {
		this.db=db;
	}
	public void Start()
	{
		db.getConnection();
	}
//	public Database getDb() {
//		return db;
//	}
//
//	public void setDb(Database db) {
//		this.db = db;
//	}
//	public void getMethod()
//	{
//		db.getConnection();
//	}
}
