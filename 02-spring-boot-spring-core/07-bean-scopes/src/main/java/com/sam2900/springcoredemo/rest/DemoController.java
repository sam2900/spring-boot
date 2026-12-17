package com.sam2900.springcoredemo.rest;

import com.sam2900.springcoredemo.common.Coach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    //define private field for dependency
    private Coach myCoach;

    //define another dependent field to study bean scopes - default is singleton
    private Coach anotherCoach;

    //Constructor injection - for multiple implementations of the dependency
    @Autowired
    public DemoController(@Qualifier("cricketCoach") Coach theCoach,
                          @Qualifier("cricketCoach") Coach theAnotherCoach){
        System.out.println("In Constructor: " + getClass().getSimpleName());
        myCoach=theCoach;
        anotherCoach=theAnotherCoach;
    }

    //define a getMapping route to access the dependency
    @GetMapping("/dailyworkout")
    public String getDailyWorkout(){
        return myCoach.getDailyWorkout();
    }

    //define a route to check dependent object references - check bean scopes
    @GetMapping("/check")
    public String check(){
        return "Comparing beans: myCoach == anotherCoach, " + (myCoach==anotherCoach);
    }
}
