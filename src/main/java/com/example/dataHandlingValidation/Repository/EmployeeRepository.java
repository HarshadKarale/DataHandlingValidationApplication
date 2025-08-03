package com.example.dataHandlingValidation.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.dataHandlingValidation.DTO.EmpResponseDTO;
import com.example.dataHandlingValidation.Entities.Employee;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
    List<Employee> findAllByEmpRoleIgnoreCase(String empRole);

	boolean existsByEmpEmail(String empEmail);
}

