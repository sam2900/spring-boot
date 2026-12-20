package com.sam2900.springrest.rest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

//below annotation is kind of like middleware/interceptor or pre or post process request
@ControllerAdvice
public class StudentRestExceptionHandler {

    //we just put our exception handler here, as a common package to be used globally

    //Add an exception handler using @ExceptionHandler
    //ExceptionHandler annotation says this method is an exception handler
    //then we define actual response type - what type of body to be used as response (the class / POJO)
    //then we also have the actual exception type we are going to handle / catch - student not found
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(StudentNotFoundException exc){
        //this exception handler can catch or handler student not found exceptions

        //create a studentErrorResponse object

        StudentErrorResponse error = new StudentErrorResponse();

        //set the values on the error response object, to return to client
        //set status code of 404 not found
        error.setStatus(HttpStatus.NOT_FOUND.value());
        //set the message for error response
        error.setMessage(exc.getMessage());
        //set the timestamp
        error.setTimeStamp(System.currentTimeMillis());

        //return studentErrorResponse entity
        return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
    }

    //Add another exception to catch all types of exception
    //we specify generic exception object to catch all types of exceptions
    @ExceptionHandler
    public ResponseEntity<StudentErrorResponse> handleException(Exception exc){
        StudentErrorResponse err=new StudentErrorResponse();

        err.setStatus(HttpStatus.BAD_REQUEST.value());
        //the message will come from generic handler, not by our code
        err.setMessage(exc.getMessage());
        err.setTimeStamp(System.currentTimeMillis());

        return new ResponseEntity<>(err,HttpStatus.BAD_REQUEST);
    }

}
