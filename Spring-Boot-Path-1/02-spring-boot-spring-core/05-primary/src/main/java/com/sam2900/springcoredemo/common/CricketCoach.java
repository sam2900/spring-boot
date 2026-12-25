package com.sam2900.springcoredemo.common;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

/*
* Component Annotation will make the class a spring bean and makes it avaialble for dependency injection
*/

@Component
@Primary
public class CricketCoach implements Coach {

    @Override
    public String getDailyWorkout(){
        return "Practice fast bowling for 15 minutes";
    }
}
