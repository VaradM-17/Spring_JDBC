package com.jdbc.springjdbc.controller;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jdbc.springjdbc.dao.EmployeeDao;
import com.jdbc.springjdbc.entity.Employee;

import lombok.AllArgsConstructor;

@RequestMapping("/api")
@RestController
@AllArgsConstructor
public class EmployeeController {
	private final EmployeeDao employeeDao;

	@PostMapping("/employees")
	public String save(@RequestBody Employee employee) {
		return employeeDao.save(employee) + " Employee added..";
	}

	@GetMapping("/employees/{id}")
	public Employee getById(@PathVariable Long id) {
		return employeeDao.getById(id);
	}

	@GetMapping("/employees")
	public List<Employee> getAllEmployees() {
		return employeeDao.getAllEmployees();
	}

	@DeleteMapping("/employees/{id}")
	public String delete(@PathVariable Long id) {
		return employeeDao.delete(id) + " Employee at id " + id + " deleted";
	}

	@PutMapping("/employees/{id}")
	public String update(@PathVariable Long id, @RequestBody Employee employee) {
		return employeeDao.update(id, employee) + "Employee at id " + id + " updated";
	}

}
