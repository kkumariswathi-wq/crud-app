package com.example.EmployeeApp.Controller;

import com.example.EmployeeApp.EmployeeAppEntity.Employee;
import com.example.EmployeeApp.Service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class EmployeeController {

        @Autowired
        private EmployeeService service;

        // LIST + ADD FORM
        @GetMapping("/employees")
        public String listEmployees(Model model) {
            model.addAttribute("employee", new Employee());
            model.addAttribute("employees", service.getAllEmployees());
            return "employees";
        }

        // SAVE
        @PostMapping("/addnewemp")
        public String saveEmployee(@ModelAttribute Employee employee) {
            service.saveEmployee(employee);
            return "redirect:/employees";
        }

        // EDIT
        @GetMapping("/edit/{rollno}")
        public String editEmployee(@PathVariable int rollno, Model model) {
            model.addAttribute("employee", service.getEmployeeById(rollno));
            return "edit-employee";
        }

        // DELETE
        @GetMapping("/delete/{rollno}")
        public String deleteEmployee(@PathVariable int rollno) {
            service.deleteEmployee(rollno);
            return "redirect:/employees";
        }
    }


