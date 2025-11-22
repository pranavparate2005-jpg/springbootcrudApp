package com.example.demo.repositories;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.entities.Employee;

import jakarta.persistence.EntityManager;



@Repository
public class EmployeeDAOImpl implements EmployeeDAO {

	@Autowired
	private EntityManager entityManager;  // Entity manager is a interface which provides the CRUD operation 
	
	@Override
	public List<Employee> get() {
		Session currentSession =  entityManager.unwrap(Session.class);
		Query<Employee> query = currentSession.createQuery("from Employee" , Employee.class);
		List<Employee> list = query.getResultList();
		return list;
	}

	@Override
	public Employee get(int id) {
		Session currentSession = entityManager.unwrap(Session.class);
		Employee employee = currentSession.get(Employee.class,id);
		return employee;
	}

	@Override
	public void save(Employee employee) {
		Session currentSession =  entityManager.unwrap(Session.class);
		currentSession.saveOrUpdate(employee);
	}

	@Override
	public void delete(int id) {
		Session currentSession = entityManager.unwrap(Session.class);
		Employee employee = currentSession.get(Employee.class, id);
		currentSession.delete(employee);
	}

	
}
