package com.luminar.service;

import java.util.List;
import com.luminar.entity.Employee;

public interface EmployeeService {

    Employee addEmployee(Employee employee);

    Employee getEmployeeById(Long id);

    List<Employee> getAllActiveEmployees();

    Employee updateEmployee(Long id, Employee employee);

    void deleteEmployee(Long id);
}
