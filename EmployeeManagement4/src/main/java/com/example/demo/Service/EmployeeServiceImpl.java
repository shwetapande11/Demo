package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Employee;
import com.example.demo.Repository.EmployeeRepository;

@Service
public class EmployeeServiceImpl implements EmployeeService{

	@Autowired
	EmployeeRepository repo;
	
	@Override
	public void saveEmployee(Employee e) {
		repo.save(e);
	}

	@Override
	public void deleteEmployee(int eId) {
		repo.deleteById(eId);
	}

	@Override
	public void deleteAllEmployee() {
		repo.deleteAll();
	}

	@Override
	public Employee getEmployee(int eId) {
		return repo.findById(eId).get();
	}

}
