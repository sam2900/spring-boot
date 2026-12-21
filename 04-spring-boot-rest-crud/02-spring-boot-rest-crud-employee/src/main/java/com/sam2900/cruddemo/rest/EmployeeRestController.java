package com.sam2900.cruddemo.rest;

import com.sam2900.cruddemo.dao.EmployeeDAO;
import com.sam2900.cruddemo.entity.Employee;
import com.sam2900.cruddemo.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.json.JsonMapper;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class EmployeeRestController {
    //Define Service Layer

    //inject service layer using CI
    private EmployeeService employeeService;

    //inject JsonMapper for patch route
    private JsonMapper jsonMapper;

    @Autowired
    public EmployeeRestController(EmployeeService employeeService, JsonMapper jsonMapper){
        this.employeeService=employeeService;
        this.jsonMapper=jsonMapper;
    }

    @GetMapping("/employees")
    public List<Employee> getEmployees(){
        return employeeService.findAll();
    }

    @GetMapping("/employees/{employeeId}")
    public Employee getEmployee(@PathVariable int employeeId){
        Employee employee = employeeService.findById(employeeId);

        if(employee==null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        return employee;
    }

    @PostMapping("/employees")
    public Employee addEmployee(@RequestBody Employee employee){
        //Just in case the client passes an id in the body set it to 0
        //this is to force a save of new item, instead of update

        //also if the type of id is defined as primitive, then 0 if as wrapper class then null
        //because jpa hibernate check for null if ids are defined as objects

        employee.setId(0);

        Employee savedEmployee = employeeService.save(employee);
        return savedEmployee;

    }

    @PutMapping("/employees")
    public Employee updateEmployee(@RequestBody Employee employee){
        Employee updatedEmployee = employeeService.save(employee);

        return updatedEmployee;
    }

    @PatchMapping("/employees/{employeeId}")
    public Employee patchEmployee(@PathVariable int employeeId, @RequestBody Map<String,Object> patchPayload){
        //Map - we are binding the payload body to map of key value pairs
        //find the employee first

        Employee employee = employeeService.findById(employeeId);
        //if employee is null throw exception
        if(employee==null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }

        //throw exception if id is present in the body
        //to now allow users to change the pk in db
        if(patchPayload.containsKey("id")){
            throw new RuntimeException("Employee id not allowed in request body - " + employeeId);
        }

        //applying the patch payload to the employee
        //we create patchedEmployee using jsonMapper
        Employee patchedEmployee = jsonMapper.updateValue(employee,patchPayload);

        //now save this patchedEmployee object
        Employee dbEmployee = employeeService.save(patchedEmployee);

        return dbEmployee;
    }

    @DeleteMapping("/employees/{employeeId}")
    public String deleteEmployee(@PathVariable int employeeId){
        Employee employee = employeeService.findById(employeeId);

        if(employee==null){
            throw new RuntimeException("Employee id not found - " + employeeId);
        }
        employeeService.deleteById(employeeId);

        return "Employee deleted with id - " + employeeId;
    }



//    //create a private field for employeeDao - constructor Injection
//    //this is a quick work to check the working - later on refactor it to use via service layer
//
//    private EmployeeDAO employeeDAO;
//
//    @Autowired
//    public EmployeeRestController(EmployeeDAO employeeDAO){
//        this.employeeDAO=employeeDAO;
//    }
//
//    //define a get route /employees to get all the employees list
//    @GetMapping("/employees")
//    public List<Employee> getEmployees(){
//        return employeeDAO.findAll();
//    }
}
