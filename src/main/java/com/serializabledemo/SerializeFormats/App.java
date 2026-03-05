package com.serializabledemo.SerializeFormats;

import java.io.IOException;
import java.sql.SQLException;

import Service.Service;

public class App 
{
    public static void main( String[] args ) throws IOException, ClassNotFoundException, SQLException
    {
        System.out.println( "Read files into serializable" );
        
        Service service=new Service();
        service.saveEmployee();
        
        System.out.println("DB to return json format");
        service.fromDBtoJson();
    }
}
