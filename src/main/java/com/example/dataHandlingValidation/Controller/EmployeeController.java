package com.example.dataHandlingValidation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.dataHandlingValidation.DTO.EmpRequestDto;
import com.example.dataHandlingValidation.DTO.EmpResponseDTO;
import com.example.dataHandlingValidation.Service.EmployeeServie;

import jakarta.validation.Valid;

@RestController
public class EmployeeController {
	@Autowired
	EmployeeServie service;
	
	@GetMapping("/check")
	public String checkWelcome() {
		int a=4;
		int b=0;
		int c=a/b;
		return "Welcome to New App!";
	}
	@PostMapping(value="/employee/register", consumes="application/xml")
	public String sendEmployee(@Valid @RequestBody EmpRequestDto requestDto) {
		 service.registerUser(requestDto);
		return "User Registered Successfully. Email Id:"+requestDto.getEmpEmail();
	}
	
	@GetMapping(value="/employee/getall", produces="application/json")
	public List<EmpResponseDTO> getAllEmployees(){
		return service.getAllEmployeesFromDb();
	}
	
	@GetMapping("/employee/getByRole")
	public List<EmpResponseDTO> getEmployeesByRole(@RequestParam(name="empRole") String role) {
		return service.getEmployeseByRoleFromRepo(role);
	}
	
	@GetMapping("/employee/get/{id}")
	public EmpResponseDTO getEmployeById(@PathVariable int id) {
		return service.getEmployeByIdFromRepo(id);
	}
	
}
