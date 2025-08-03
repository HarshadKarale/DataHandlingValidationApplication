package com.example.dataHandlingValidation.DTO;

import com.fasterxml.jackson.dataformat.xml.annotation.JacksonXmlRootElement;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;
@JacksonXmlRootElement(localName="Employee")
public class EmpRequestDto {
	private int empId;
	@Size(min=3, max=20)
	private String empName;
	@Email
	private String empEmail;
	private String empRole;
	
	
	
	public EmpRequestDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public EmpRequestDto(int empId, String empName, String empEmail, String empRole) {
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
