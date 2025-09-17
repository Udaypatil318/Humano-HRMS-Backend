package com.humano.humanoservice.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.entity.Employee;

public interface EmployeeService {

	GenericResponseEntity addEmployee(Employee employee);

	Employee getEmployeeById(Long id);

	Page<Employee> getAllEmployeesPage(Direction direction, int page, int size, String search);

}
