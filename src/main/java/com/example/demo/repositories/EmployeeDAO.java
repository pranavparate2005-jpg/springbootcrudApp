package com.example.demo.repositories;

import java.util.List;

import com.example.demo.entities.Employee;



public interface EmployeeDAO {

	List<Employee> get();
	
	Employee get(int id);
	
	void save(Employee employee);
	
	void delete(int id);
	
	
}
