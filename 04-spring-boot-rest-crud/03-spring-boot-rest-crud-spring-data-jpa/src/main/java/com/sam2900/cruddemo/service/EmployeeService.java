package com.sam2900.cruddemo.service;

import com.sam2900.cruddemo.entity.Employee;

import java.util.List;

public interface EmployeeService {
    //service layer
    //define method declaration

    List<Employee> findAll();

    Employee findById(int id);

    Employee save(Employee employee);

    void deleteById(int id);
}
