package com.example.EmployeeApp.Service;

import com.example.EmployeeApp.EmployeeAppEntity.Employee;
import java.util.List;
public interface EmployeeService {
    List<Employee> getAllEmployees();
    Employee getEmployeeById(int id);
    Employee saveEmployee(Employee employee);
    Employee updateEmployee(int id, Employee employee);
    Employee deleteEmployee(int id);
}
