package com.sam2900.springcoredemo.common;

/*
Here we are not using component annotation on purpose
- Component makes a class spring bean and candidate for Dependency injection
- here the idea is to make 3rd party libraries to be used as spring bean where we cannot or do not have component annotation
 */


public class SwimCoach implements Coach{

    public SwimCoach(){
        System.out.println("In constructor: " + getClass().getSimpleName());
    }

    @Override
    public String getDailyWorkout() {
        return "Swim a 1000 meters as a warm up";
    }
}
