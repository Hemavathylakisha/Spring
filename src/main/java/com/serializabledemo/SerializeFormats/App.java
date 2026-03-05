package com.serializabledemo.SerializeFormats;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.List;

import com.Employee.Employee;
import com.Employee.Project;
import com.Employee.TeamMember;

import Service.Service;

public class App 
{
    public static void main( String[] args ) throws IOException, ClassNotFoundException, SQLException
    {
        System.out.println( "Read files into serializable" );
        
        Service service=new Service();
//        service.saveEmployee();
//        
//        System.out.println("DB to return json format");
//        service.fromDBtoJson();
        
        System.out.println("Employee data");
        
        //employee 
        Employee emp=new Employee();
        
        emp.setId(1);
        emp.setName("Hema");
        emp.setRole("Full stack developer");
        List<String> skills=Arrays.asList("Java","React","MySQL","Springboot");
        emp.setSkills(skills);
        
        //team
        TeamMember t1 = new TeamMember();
        t1.setMemberId(1);
        t1.setName("Rahul");
        t1.setRole("Backend Developer");

        TeamMember t2 = new TeamMember();
        t2.setMemberId(2);
        t2.setName("Priya");
        t2.setRole("Frontend Developer");

        List<TeamMember> team = Arrays.asList(t1,t2);
        
        //project
        Project project = new Project();
        project.setProjectId("P101");
        project.setTitle("Ecommerce System");
        project.setDurationMonths(6);
        project.setTeam(team);
        
        List<Project> projects = Arrays.asList(project);
        emp.setProjects(projects);
        
        service.storeEmployee(emp);
    }
}
