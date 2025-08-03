package com.example.dataHandlingValidation.DTO;

public class EmpResponseDTO {
	private int empId;
	private String empName;
	private String empEmail;
	private String empRole;
	
	
	
	public EmpResponseDTO() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmpResponseDTO(int empId, String empName, String empEmail, String empRole) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.empEmail = empEmail;
		this.empRole = empRole;
	}
	public int getEmpId() {
		return empId;
	}
	public void setEmpId(int empId) {
		this.empId = empId;
	}
	public String getEmpName() {
		return empName;
	}
	public void setEmpName(String empName) {
		this.empName = empName;
	}
	public String getEmpEmail() {
		return empEmail;
	}
	public void setEmpEmail(String empEmail) {
		this.empEmail = empEmail;
	}
	public String getEmpRole() {
		return empRole;
	}
	public void setEmpRole(String empRole) {
		this.empRole = empRole;
	}
}
