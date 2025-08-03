package com.example.dataHandlingValidation.Service;

import java.util.List;
import java.util.Optional;

import com.example.dataHandlingValidation.DTO.EmpRequestDto;
import com.example.dataHandlingValidation.DTO.EmpResponseDTO;
import com.example.dataHandlingValidation.Entities.Employee;

public interface EmployeeServie {
	public void registerUser(EmpRequestDto employee);
	public EmpResponseDTO getEmployeByIdFromRepo(int id);
	public List<EmpResponseDTO> getEmployeseByRoleFromRepo(String empRole);
	public List<EmpResponseDTO> getAllEmployeesFromDb();
}
