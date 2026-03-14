package com.tka.pojo;

public class Department {
	private int departmentID;
	private String departmentName;
	private String desgination;
	
	
	
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Department(int departmentID, String departmentName, String desgination) {
		super();
		this.departmentID = departmentID;
		this.departmentName = departmentName;
		this.desgination = desgination;
	}
	public int getDepartmentID() {
		return departmentID;
	}
	public void setDepartmentID(int departmentID) {
		this.departmentID = departmentID;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public String getDesgination() {
		return desgination;
	}
	public void setDesgination(String desgination) {
		this.desgination = desgination;
	}
	
	@Override
	public String toString() {
		return "Department [departmentID=" + departmentID + ", departmentName=" + departmentName + ", desgination="
				+ desgination + "]";
	}
	
	
}
