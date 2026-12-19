package com.sam2900.cruddemo;

import com.sam2900.cruddemo.dao.StudentDAO;
import com.sam2900.cruddemo.entity.Student;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CruddemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(CruddemoApplication.class, args);
	}

	@Bean
	public CommandLineRunner commandLineRunner(StudentDAO studentDAO){
		return runner -> {
			//1: Create
			//custom code to create the student and pass studentDao
			//createStudent(studentDAO);
			//createMultipleStudents(studentDAO);

			//2: Read
			//readStudent(studentDAO);

			//2: Query objects
			//queryForStudents(studentDAO);
			//queryForStudentsByLastName(studentDAO);

			//3: Update objects
			//updateStudent(studentDAO);

			//4: Delete objects
			//deleteStudent(studentDAO);

			//deleteAll
			deleteAllStudents(studentDAO);
		};
	}

	private void deleteAllStudents(StudentDAO studentDAO){
		System.out.println("Deleting all students");
		int numRowsDeleted = studentDAO.deleteAll();
		System.out.println("Deleted row count: " + numRowsDeleted);
	}

	private void deleteStudent(StudentDAO studentDAO){
		studentDAO.delete(1);
		System.out.println("Student deleted with id: " + 1);
	}

	private void updateStudent(StudentDAO studentDAO){
		//find the student object using PK
		int studentId = 1;
		System.out.println("Getting student with id: " + studentId);

		Student myStudent = studentDAO.findById(studentId);
		System.out.println("Updating student ...");

		//change first name to Scooby
		myStudent.setFirstName("Scooby");
		//update the student object
		studentDAO.update(myStudent);

		System.out.println("Updated student: " + myStudent);
	}

	private void queryForStudentsByLastName(StudentDAO studentDAO){
		//get a list of students
		List<Student> students = studentDAO.findByLastName("shelby");

		for(Student s: students){
			System.out.println(s);
		}
	}

	private void queryForStudents(StudentDAO studentDAO){
		//get list of students
		List<Student> students = studentDAO.findAll();

		//display list of students
		for(Student s: students){
			System.out.println(s);
		}
	}

	private void readStudent(StudentDAO studentDAO){
		//create a student
		System.out.println("Create a new student object ...");
		Student tempStudent = new Student("Daffy","Duck","daffy@email.com");

		//save a student
		System.out.println("Saving the student ...");
		studentDAO.save(tempStudent);

		//display id of the student
		int theId = tempStudent.getId();
		System.out.println("Saved student. Generated Id: " + theId);

		//retrieve student based on the id: primary key
		System.out.println("Retrieving the student with id: " + theId);
		Student myStudent = studentDAO.findById(theId);

		//display the fetched student
		System.out.println("Found the student: " + myStudent);
	}

	private void createMultipleStudents(StudentDAO studentDAO){
		System.out.println("Creating 3 student objects ...");
		Student tempStudent1 = new Student("thomas","shelby","thomas@shelby.com");
		Student tempStudent2 = new Student("arthur","shelby","arthur@shelby.com");
		Student tempStudent3 = new Student("johnny","shelby","johnny@shelby.com");

		System.out.println("Saving 3 students ...");
		studentDAO.save(tempStudent1);
		studentDAO.save(tempStudent2);
		studentDAO.save(tempStudent3);

		System.out.println("Students saved.");
		System.out.println("Student 1 Id:" + tempStudent1.getId());
		System.out.println("Student 2 Id:" + tempStudent2.getId());
		System.out.println("Student 3 Id:" + tempStudent3.getId());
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
