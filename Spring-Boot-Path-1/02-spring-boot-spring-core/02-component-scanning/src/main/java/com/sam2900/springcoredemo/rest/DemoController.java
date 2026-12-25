package com.sam2900.springcoredemo.rest;

import com.sam2900.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    //define private field for depenency
    private Coach myCoach;

    //define constructor for dependency injection
    //Autowired annotation tells spring to inject dependency

    @Autowired
    public DemoController(Coach theCoach){
        myCoach=theCoach;
    }


    //define a getMapping route to access the dependency
    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }
}
