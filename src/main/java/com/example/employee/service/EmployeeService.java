package com.example.employee.service;

import com.example.employee.model.Employee;

import java.util.List;

public interface EmployeeService {

    Employee create(Employee employee);

    Employee getById(String id);

    List<Employee> getAll();

    List<Employee> getByDepartment(String department);

    Employee update(String id, Employee employee);

    void delete(String id);
}
