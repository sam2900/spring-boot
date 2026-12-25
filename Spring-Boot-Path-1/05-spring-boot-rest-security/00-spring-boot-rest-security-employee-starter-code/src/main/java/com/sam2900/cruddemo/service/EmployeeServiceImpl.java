package com.sam2900.cruddemo.service;

import com.sam2900.cruddemo.dao.EmployeeRepository;
import com.sam2900.cruddemo.entity.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeServiceImpl implements EmployeeService{

   //inject employee repo - spring data jpa repo
    private EmployeeRepository employeeRepository;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepository){
        this.employeeRepository=employeeRepository;
    }

    @Override
    public List<Employee> findAll(){
        return employeeRepository.findAll();
    }

    @Override
    public Employee findById(int id) {
        Optional<Employee> result = employeeRepository.findById(id);
        Employee employee=null;

        if(result.isPresent()){
            employee=result.get();
        }else{
            //employee not found
            throw new RuntimeException("Employee not found id - " + id );
        }
        return employee;
    }

    //-
    //- also we can remove transactional annotation since jpaRepo provides this functionality out of the box
    //
    @Override
    public Employee save(Employee employee) {
        return employeeRepository.save(employee);
    }

    @Override
    public void deleteById(int id) {
        employeeRepository.deleteById(id);
    }

}
