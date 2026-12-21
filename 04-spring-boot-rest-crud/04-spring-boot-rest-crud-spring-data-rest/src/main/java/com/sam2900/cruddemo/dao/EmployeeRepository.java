package com.sam2900.cruddemo.dao;

import com.sam2900.cruddemo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

//to configure the resource path, use the below annotation
//instead of /employees, we will have /members now
//@RepositoryRestResource(path = "members")
public interface EmployeeRepository extends JpaRepository<Employee,Integer> {
    //no need to provide implementation
}
