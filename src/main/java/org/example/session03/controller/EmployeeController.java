package org.example.session03.controller;

import org.example.session03.model.Employee;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping(value = {"/","/employees"})
public class EmployeeController {

    @GetMapping
    public String getEmployees(Model model) {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Đinh Quang Huy", "Đào tạo", 12000),
                new Employee(2, "Nguyễn Đức Anh", "Đào tạo", 9500),
                new Employee(3, "Nguyễn Việt Trung", "Đào tạo", 15000)
        );
        model.addAttribute("employees", employees);
        return "employee-list";
    }
}
