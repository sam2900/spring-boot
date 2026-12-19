package com.sam2900.cruddemo;

import com.sam2900.cruddemo.dao.StudentDAO;
import com.sam2900.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {
			//custom code to create the student and pass studentDao
			createStudent(studentDAO);
		};
	}

	private void createStudent(StudentDAO studentDAO){
		//create student object
		System.out.println("Creating new student object ...");
		Student tempStudent = new Student("john","doe","john@email.com");

		//save the student object
		System.out.println("Saving the student ...");
		studentDAO.save(tempStudent);

		//display the id of saved student
		System.out.println("Saved student. Generated Id: " + tempStudent.getId());
	}
}
