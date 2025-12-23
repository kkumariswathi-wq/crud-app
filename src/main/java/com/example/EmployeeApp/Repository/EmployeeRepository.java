package com.example.EmployeeApp.Repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.EmployeeApp.EmployeeAppEntity.Employee;
/**
 * Created by HP on 17-Dec-25.
 */
public interface EmployeeRepository extends JpaRepository<Employee,Integer>{
}
