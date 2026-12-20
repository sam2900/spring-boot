package com.sam2900.springrest.rest;

import com.sam2900.springrest.entity.Student;
import jakarta.annotation.PostConstruct;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class StudentRestController {

    //define a student list field with the class - to avoid duplication of code
    private List<Student> theStudents;

    //define a @PostConstruct method, to load data into theStudents list post bean construction
    //called only once when its given is constructed
    @PostConstruct
    public void loadData(){
        Student student1 = new Student("Thomas","Shelby");
        Student student2 = new Student("Arthur","Shelby");
        Student student3 = new Student("Johnny","Shelby");

        theStudents = new ArrayList<>();
        theStudents.add(student1);
        theStudents.add(student2);
        theStudents.add(student3);
    }


    //define a get route /students --> returns the list of students
    //remember jackson will handle data binding automatically
    @GetMapping("/students")
    public List<Student> getStudents(){
        //Student student1 = new Student("Thomas","Shelby");
        //Student student2 = new Student("Arthur","Shelby");
        //Student student3 = new Student("Johnny","Shelby");

        //List<Student> students = new ArrayList<>();
        //students.add(student1);
        //students.add(student2);
        //students.add(student3);

        return theStudents;
    }

    //define a get route /students/{studentId} -- path variable - retrieve single student by id
    //@PathVariable to bind the path variable studentId from route to the function parameter studentId -- both should match
    @GetMapping("/students/{studentId}")
    public Student getStudent(@PathVariable int studentId){
        //logic is based on index - ideally it should be studentId-1 -> to search

        //check studentId against the list size -- IOOB Exception
        if((studentId<0 || studentId>= theStudents.size())){
            throw new StudentNotFoundException("Student id not found - " + studentId);
        }
        return theStudents.get(studentId);
    }
//
    //below code is moved to global exception handling

//    //Add an exception handler using @ExceptionHandler
//    //ExceptionHandler annotation says this method is an exception handler
//    //then we define actual response type - what type of body to be used as response (the class / POJO)
//    //then we also have the actual exception type we are going to handle / catch - student not found
//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
//        //this exception handler can catch or handler student not found exceptions
//
//        //create a studentErrorResponse object
//
//        StudentErrorResponse error = new StudentErrorResponse();
//
//        //set the values on the error response object, to return to client
//        //set status code of 404 not found
//        error.setStatus(HttpStatus.NOT_FOUND.value());
//        //set the message for error response
//        error.setMessage(exc.getMessage());
//        //set the timestamp
//        error.setTimeStamp(System.currentTimeMillis());
//
//        //return studentErrorResponse entity
//        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
//    }
//
//    //Add another exception to catch all types of exception
//    //we specify generic exception object to catch all types of exceptions
//    @ExceptionHandler
//    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
//        StudentErrorResponse err=new StudentErrorResponse();
//
//        err.setStatus(HttpStatus.BAD_REQUEST.value());
//        //the message will come from generic handler, not by our code
//        err.setMessage(exc.getMessage());
//        err.setTimeStamp(System.currentTimeMillis());
//
//        return new ResponseEntity<>(err,HttpStatus.BAD_REQUEST);
//    }

}
