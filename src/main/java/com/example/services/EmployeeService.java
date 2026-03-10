package com.example.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.entity.Employee;
import com.example.exceptions.EmployeeNotFoundException;
import com.example.repository.EmployeeRepo;

@Service
public class EmployeeService {

	@Autowired
	private EmployeeRepo repo;

	public Employee createEmployee(Employee employee) {
		return repo.save(employee);
	}

	public List<Employee> getEmployees() {
		return repo.findAll();
	}

	public Employee getEmployeeById(Long id) {
		return repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));

	}

	public void deleteEmployee(Long id) {
		Employee employee = repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
		repo.deleteById(id);
	}

	public Employee updateEmployeeById(Long id, Employee emp) {
		Employee employee = repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
		employee.setName(emp.getName());
		employee.setEmail(emp.getEmail());
		employee.setPhnNo(emp.getPhnNo());

		return repo.save(employee);
	}

	public Employee patchEmployeeById(Long id, Employee emp) {
		Employee employee = repo.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
		if (emp.getName() != null) {
			employee.setName(emp.getName());
		}
		if (emp.getEmail() != null) {
			employee.setEmail(emp.getEmail());
		}
		if (emp.getPhnNo() != null) {
			employee.setPhnNo(emp.getPhnNo());
		}
		return repo.save(employee);
	}

}
