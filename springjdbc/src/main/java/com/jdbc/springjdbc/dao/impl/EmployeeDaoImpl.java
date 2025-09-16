package com.jdbc.springjdbc.dao.impl;

import java.util.List;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.jdbc.springjdbc.dao.EmployeeDao;
import com.jdbc.springjdbc.entity.Employee;

import lombok.AllArgsConstructor;

@Repository
@AllArgsConstructor
public class EmployeeDaoImpl implements EmployeeDao {

	private final JdbcTemplate jdbcTemplate;

	@Override
	public int save(Employee employee) {
		return jdbcTemplate.update("insert into employee (name,email,department) values (?,?,?)", employee.getName(),
				employee.getEmail(), employee.getDepartment());
	}

	@Override
	public Employee getById(Long id) {
		return jdbcTemplate.queryForObject("select * from employee where id=?",
				new BeanPropertyRowMapper<Employee>(Employee.class), id);
	}

	@Override
	public List<Employee> getAllEmployees() {
		return jdbcTemplate.query("select * from employee", new BeanPropertyRowMapper<>(Employee.class));
	}

	@Override
	public int delete(Long id) {
		return jdbcTemplate.update("delete from employee where id=?", id);
	}

	@Override
	public int update(Long id, Employee employee) {
		return jdbcTemplate.update("update employee set name=?, email=?, department=? where id=?", employee.getName(),
				employee.getEmail(), employee.getDepartment(), id);
	}
}
