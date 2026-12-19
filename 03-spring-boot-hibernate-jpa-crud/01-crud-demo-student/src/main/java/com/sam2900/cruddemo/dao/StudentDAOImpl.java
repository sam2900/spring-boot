package com.sam2900.cruddemo.dao;

import com.sam2900.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

//supports component scanning for DAO and provide translation for JDBC exceptions
@Repository
public class StudentDAOImpl implements StudentDAO{
    private EntityManager entityManager;

    @Autowired
    public StudentDAOImpl(EntityManager theEntityManager){
        //injecting the entity manager - DI
        entityManager=theEntityManager;
    }

    //provide implementation of studentDAO method
    //Transactional annotation provide transaction properties
    @Override
    @Transactional
    public void save(Student theStudent){
        entityManager.persist(theStudent);
    }
}
