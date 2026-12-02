package com.anirudh.training;

public class Office {
	
	String officeName;
	String employeeName;
	String officeAddress;
	int hoursWorked;
	
	public void setOfficeBranchName (String officeName) {
		this.officeName = officeName;
	}
	
	public void setEmployeeName (String employeeName) {
		this.employeeName = employeeName;
	}
	
	public void setOfficeLocationAdd (String officeAddress) {
		this.officeAddress = officeAddress;
	}
	
	public void setEmpHoursWorked (int hoursWorked) {
		this.hoursWorked = hoursWorked;
	}
	
	public String getOfficeBranchName() {
		return officeName;
	}
	
	public String getEmployeeName() {
		return employeeName;
	}
	
	public String getOfficeLocationAdd () {
		return officeAddress;
	}
	
	public int getEmpHoursWorked () {
		return hoursWorked;
	}
	
}
