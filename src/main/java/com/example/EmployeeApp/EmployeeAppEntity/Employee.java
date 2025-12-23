package com.example.EmployeeApp.EmployeeAppEntity;

import javax.persistence.*;

/**
 * Created by HP on 17-Dec-25.
 */
@Entity
@Table(name="employee")
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int rollno;
    @Column(name = "employee_name")
    private String name;
    @Column(name = "employee_salary")
    private double salary;
    @Column(name = "employee_branch")
    private String branch;


    public int getRollno() {
        return rollno;
    }

    public void setRollno(int rollno) {
        this.rollno = rollno;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

}