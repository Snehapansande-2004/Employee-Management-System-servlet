package com.tka.pojo;

public class Employee {
private int employeeID;
private String employeeFirstName;
private String employeeLastName;
private String employeeEmail;
private String employeePhoneNo;
private String employeeDepartement;
private String employeeRole;
public Employee() {
	super();
	// TODO Auto-generated constructor stub
}
public Employee(int employeeID, String employeeFirstName, String employeeLastName, String employeeEmail,
		String employeePhoneNo, String employeeDepartement, String employeeRole) {
	super();
	this.employeeID = employeeID;
	this.employeeFirstName = employeeFirstName;
	this.employeeLastName = employeeLastName;
	this.employeeEmail = employeeEmail;
	this.employeePhoneNo = employeePhoneNo;
	this.employeeDepartement = employeeDepartement;
	this.employeeRole = employeeRole;
}
public int getEmployeeID() {
	return employeeID;
}
public void setEmployeeID(int employeeID) {
	this.employeeID = employeeID;
}
public String getEmployeeFirstName() {
	return employeeFirstName;
}
public void setEmployeeFirstName(String employeeFirstName) {
	this.employeeFirstName = employeeFirstName;
}
public String getEmployeeLastName() {
	return employeeLastName;
}
public void setEmployeeLastName(String employeeLastName) {
	this.employeeLastName = employeeLastName;
}
public String getEmployeeEmail() {
	return employeeEmail;
}
public void setEmployeeEmail(String employeeEmail) {
	this.employeeEmail = employeeEmail;
}
public String getEmployeePhoneNo() {
	return employeePhoneNo;
}
public void setEmployeePhoneNo(String employeePhoneNo) {
	this.employeePhoneNo = employeePhoneNo;
}
public String getEmployeeDepartement() {
	return employeeDepartement;
}
public void setEmployeeDepartement(String employeeDepartement) {
	this.employeeDepartement = employeeDepartement;
}
public String getEmployeeRole() {
	return employeeRole;
}
public void setEmployeeRole(String employeeRole) {
	this.employeeRole = employeeRole;
}
@Override
public String toString() {
	return "Employee [employeeID=" + employeeID + ", employeeFirstName=" + employeeFirstName + ", employeeLastName="
			+ employeeLastName + ", employeeEmail=" + employeeEmail + ", employeePhoneNo=" + employeePhoneNo
			+ ", employeeDepartement=" + employeeDepartement + ", employeeRole=" + employeeRole + "]";
}





}
