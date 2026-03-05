package com.sample.SampleSpring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class App 
{
    public static void main( String[] args )
    {
    	
       ApplicationContext context=new AnnotationConfigApplicationContext(BeanConfig.class);
       
       //java based configuration && Annotation based configuration
       //constructor injection, setter injection
//	      One oneob =context.getBean(One.class);
//	      oneob.start();
      
       
       //loosely coupled achieved by constructor injection for both java based and annotation based
       Starter obj=context.getBean(Starter.class);
       obj.Start();
       
//       Mysql mysqlobj=new Mysql();
//       Postgre postgreobj=new Postgre();
//       
//       Starter obj=new Starter(mysqlobj);
//       obj.start();
       
       //Scope - singleton 
//       Myscope singletonobj= context.getBean(Myscope.class);
//       Myscope singletonobj1= context.getBean(Myscope.class);
//       
//       System.out.println(singletonobj);
//       System.out.println(singletonobj1);
       
       //prototype
//       Myscope prototypeobj= context.getBean(Myscope.class);
//       Myscope prototypeobj1= context.getBean(Myscope.class);
//       
//       System.out.println(prototypeobj);
//       System.out.println(prototypeobj1);
    }
}
