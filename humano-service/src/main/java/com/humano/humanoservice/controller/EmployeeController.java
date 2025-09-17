package com.humano.humanoservice.controller;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort.Direction;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.humano.ampojo.dto.GenericResponseEntity;
import com.humano.ampojo.entity.Employee;
import com.humano.humanoservice.service.EmployeeService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {

	private final EmployeeService employeeService;

	public EmployeeController(EmployeeService employeeService) {
		this.employeeService = employeeService;
	}

	@PostMapping("/add")
	public ResponseEntity<GenericResponseEntity> addEmployee(@RequestBody Employee employee) {
		GenericResponseEntity gen = employeeService.addEmployee(employee);
		return new ResponseEntity<>(gen, HttpStatus.CREATED);
	}

	@GetMapping("/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
	}
	
	@GetMapping("/all")
	public Page<Employee> getAllEmployeesPage(HttpServletRequest httpServletRequest,
			@RequestParam(defaultValue = "DESC") Direction direction, @RequestParam(required = false) String search,
			@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size) {
		return employeeService.getAllEmployeesPage(direction, page, size, search);
	}


}
