package com.sam2900.springboot.demo.mycoolapp.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FunRestController {

    //Expose "/" route that returns hello world
    @GetMapping("/")
    public String sayHello(){
        return "Hello World";
    }
}
