package com.sam2900.cruddemo.dao;

import com.sam2900.cruddemo.entity.Student;

import java.util.List;

public interface StudentDAO {
    //CRUD App

    //1: Save/persist - Create
    void save(Student theStudent);

    //2: Read/Retrieve - Read
    Student findById(Integer id);

    //2: Querying objects - JPA / JPQL
    //returns list of students
    List<Student> findAll();

    List<Student> findByLastName(String lastName);

    //3: Update
    void update(Student theStudent);

    //4: Delete
    void delete(Integer id);

    int deleteAll();
}
