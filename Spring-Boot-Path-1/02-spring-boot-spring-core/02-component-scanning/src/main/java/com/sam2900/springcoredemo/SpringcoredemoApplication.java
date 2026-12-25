package com.sam2900.springcoredemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
//
// In case of components present outside base package
//
//@SpringBootApplication(
//		scanBasePackages = {"com.sam2900.springcoredemo","com.sam2900.util"}
//)

@SpringBootApplication
public class SpringcoredemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringcoredemoApplication.class, args);
	}

}
