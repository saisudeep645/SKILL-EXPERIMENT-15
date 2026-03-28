package com.example.jwt.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {

    @GetMapping("/add")
    public String addEmployee(){
        return "Employee Added";
    }

    @GetMapping("/delete")
    public String deleteEmployee(){
        return "Employee Deleted";
    }
}