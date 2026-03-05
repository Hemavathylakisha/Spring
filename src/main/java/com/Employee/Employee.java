package com.Employee;

import java.io.Serializable;
import java.util.List;

import com.Employee.Project;

public class Employee implements Serializable{
		private int id;
	    private String name;
	    private String role;
	    private List<String> skills;
	    private List<Project> projects;

	    public Employee() {}

		public int getId() {
			return id;
		}

		public void setId(int id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getRole() {
			return role;
		}

		public void setRole(String role) {
			this.role = role;
		}

		public List<String> getSkills() {
			return skills;
		}

		public void setSkills(List<String> skills) {
			this.skills = skills;
		}

		public List<Project> getProjects() {
			return projects;
		}

		public void setProjects(List<Project> projects) {
			this.projects = projects;
		}
	    
	    
}
