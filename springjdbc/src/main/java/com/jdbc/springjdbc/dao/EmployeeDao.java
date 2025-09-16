package com.jdbc.springjdbc.dao;

import java.util.List;

import com.jdbc.springjdbc.entity.Employee;

public interface EmployeeDao {

	int save(Employee employee);

	Employee getById(Long id);

	List<Employee> getAllEmployees();

	int delete(Long id);

	int update(Long id, Employee employee);
}
