package com.example.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.entity.Employee;
import com.example.services.EmployeeService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins="*")

public class EmployeeController {
	
	@Autowired
	private EmployeeService employeeService;
	
	@PostMapping("/employee")
	public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee) {
		Employee savedEmployee=employeeService.createEmployee(employee);
		
		 return ResponseEntity.status(HttpStatus.CREATED).body(savedEmployee);
	}
  
	@GetMapping("/employees")
	public ResponseEntity<List<Employee>> getEmployee() {
		List<Employee> employees=employeeService.getEmployees();
		
		return ResponseEntity.ok(employees);
	}
	
	@GetMapping("/employee/{id}")
	public Employee getEmployeeById(@PathVariable Long id) {
		return employeeService.getEmployeeById(id);
	}
	
	@DeleteMapping("/employee/{id}")
	public ResponseEntity<Void> deleteEmployee(@PathVariable Long id){
		employeeService.deleteEmployee(id);
		return ResponseEntity.noContent().build();
		
	}
	
	@PutMapping("/employee/{id}")
	public ResponseEntity<Employee> updateEmployeeById(@PathVariable Long id, @RequestBody Employee employee)
	{
		Employee updateEmp=employeeService.updateEmployeeById(id, employee);
		return ResponseEntity.ok(updateEmp);
	}
	
	@PatchMapping("employee/{id}")
	public ResponseEntity<Employee> patchEmployeeById(@PathVariable Long id, @RequestBody Employee employee)
	{
		Employee updateEmp=employeeService.patchEmployeeById(id, employee);
		return ResponseEntity.ok(updateEmp);
	}
	
	
}
