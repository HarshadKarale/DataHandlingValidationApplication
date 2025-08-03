package com.example.dataHandlingValidation.Service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.query.parser.Part.IgnoreCaseType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.example.dataHandlingValidation.DTO.EmpRequestDto;
import com.example.dataHandlingValidation.DTO.EmpResponseDTO;
import com.example.dataHandlingValidation.Entities.Employee;
import com.example.dataHandlingValidation.ExceptionHandler.EmployeeAlreadyExistsException;
import com.example.dataHandlingValidation.ExceptionHandler.EmployeeNotFoundException;
import com.example.dataHandlingValidation.Repository.EmployeeRepository;
import com.fasterxml.jackson.databind.EnumNamingStrategies.CamelCaseStrategy;
@Service
public class EmployeeServiceImpl implements EmployeeServie{
	@Autowired
	EmployeeRepository repository;

	@Override
	public void registerUser(EmpRequestDto empDto) {
		// TODO Auto-generated method stub
		if(repository.existsByEmpEmail(empDto.getEmpEmail())) {
			throw new EmployeeAlreadyExistsException("User Already Exists! Please Try to Login.");
		}
		Employee emp=new Employee();
		
		emp.setEmpId(empDto.getEmpId());
		emp.setEmpName(empDto.getEmpName());
		emp.setEmpEmail(empDto.getEmpEmail());
		emp.setEmpRole(empDto.getEmpRole());
		repository.save(emp);
	}
	public EmpResponseDTO getEmployeByIdFromRepo(int id) {
		return repository.findById(id)
					.map(e->new EmpResponseDTO(e.getEmpId(), e.getEmpName(), e.getEmpEmail(), e.getEmpRole()))
					.orElseThrow(()->new EmployeeNotFoundException("Employee with ID " + id + " not found")); 	 	 	 	 	
	}
	@Override
	public List getEmployeseByRoleFromRepo(String empRole) {
		return repository.findAllByEmpRoleIgnoreCase(empRole);
	}
	
	public List<EmpResponseDTO> getAllEmployeesFromDb() {
		List<Employee> employees = repository.findAll();
	    return employees.stream()
	            .map(e -> new EmpResponseDTO(e.getEmpId(), e.getEmpName(), e.getEmpEmail(), e.getEmpRole()))
	            .toList();
	}
	
}
