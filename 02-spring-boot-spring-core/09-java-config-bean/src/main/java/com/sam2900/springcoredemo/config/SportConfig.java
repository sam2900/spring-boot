package com.sam2900.springcoredemo.config;

import com.sam2900.springcoredemo.common.Coach;
import com.sam2900.springcoredemo.common.SwimCoach;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SportConfig {

    //define bean method to configure the bean
    //Bean id defaults to the below method name: swimCoach
    @Bean
    public Coach swimCoach(){
        //we manually create and return the instance of the implementation or dependency, which would have been created
        //via component annotation but here we do it ourselves

        //we are mannually handling the construction
        return new SwimCoach();
    }

    //to give custom bean id use the below
    //@Bean("aquatic") --> now the bean id will be aquatic
}

/*
Main use case of bean annotation is to take existing 3rd part class and expose as a spring bean
 */
