package com.example.EmployeeApp.Service;

import com.example.EmployeeApp.EmployeeAppEntity.Employee;
import com.example.EmployeeApp.Repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceImplmnt implements EmployeeService {

    @Autowired
    private EmployeeRepository repo;

    @Override
    public List<Employee> getAllEmployees() {
        return repo.findAll();
    }

    @Override
    public Employee getEmployeeById(int id) {
        Optional<Employee> employee = repo.findById(id);
        return employee.orElse(null);  // return null if not found
    }
    @Override
    public Employee saveEmployee(Employee employee) {
        return repo.save(employee);
    }

    @Override
    public Employee updateEmployee(int id, Employee updatedEmployee) {
        Optional<Employee> existingEmployee = repo.findById(id);
        if (existingEmployee.isPresent()) {
            Employee employee = existingEmployee.get();
            employee.setName(updatedEmployee.getName());
            employee.setBranch(updatedEmployee.getBranch());
            return repo.save(employee);
        } else {
            return null; // or throw an exception
        }
    }

    @Override
    public Employee deleteEmployee(int id) {
        Optional<Employee> existingEmployee = repo.findById(id);
        if (existingEmployee.isPresent()) {
            repo.delete(existingEmployee.get());
            return existingEmployee.get();
        } else {
            return null; // or throw an exception
        }
    }
}

