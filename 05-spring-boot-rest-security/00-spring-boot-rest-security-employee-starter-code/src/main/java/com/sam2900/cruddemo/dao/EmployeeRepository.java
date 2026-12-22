package com.sam2900.cruddemo.dao;

import com.sam2900.cruddemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    //no need to provide implementation
}
