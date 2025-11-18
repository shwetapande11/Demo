package com.example.demo.Service;

import com.example.demo.Entity.Employee;

public interface EmployeeService {
	
	public void saveEmployee(Employee e);
	public void deleteEmployee(int eId);
	public void deleteAllEmployee();
	public Employee getEmployee(int eId);

}
