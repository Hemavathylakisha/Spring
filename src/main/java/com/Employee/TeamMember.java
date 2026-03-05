package com.Employee;

import java.io.Serializable;

public class TeamMember implements Serializable{
	private int memberId;
    private String name;
    private String role;

    public TeamMember() {}

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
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
    
    
}

