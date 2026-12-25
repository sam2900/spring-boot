package com.sam2900.cruddemo.dao;

import com.sam2900.cruddemo.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

    //1: Create
    //Transactional annotation provide transaction properties
    @Override
    @Transactional
    public void save(Student theStudent){
        entityManager.persist(theStudent);
    }

    //2: Read
    @Override
    public Student findById(Integer id){
        //Student.class is the entity class & id is the PK
        return entityManager.find(Student.class,id);
    }

    //2: Querying objects - JPA / JPQL
    //returns list of students
    @Override
    public List<Student> findAll(){
        //create query
        //here Student is the name of the JPA entity (the className) not the actual table name
        //All JPQL syntax are based on entity name and entity fields
        TypedQuery<Student> createQuery = entityManager.createQuery("FROM Student", Student.class);

        //Enhancement to order the result list by lastName
        //TypedQuery<Student> createQuery = entityManager.createQuery("From Student order by lastName",Student.class);

        //return query results
        return createQuery.getResultList();
    }

    @Override
    public List<Student> findByLastName(String lastName) {
        //used for named parameters
        //JPQL named parameters are prefixed with :
        TypedQuery<Student> theQuery = entityManager.createQuery("From Student where lastName = :theData", Student.class);

        //set query parameters
        theQuery.setParameter("theData",lastName);

        return theQuery.getResultList();

    }

    //3: Update objects
    @Override
    @Transactional
    public void update(Student theStudent){
        entityManager.merge(theStudent);
    }

    //4: Delete objects
    @Override
    @Transactional
    public void delete(Integer id){
        //first find the student
        Student myStudent = entityManager.find(Student.class,id);
        //here find the using EM - can also be done in main class, where we can use findById method


        entityManager.remove(myStudent);
    }

    //delete all students
    @Override
    @Transactional
    public int deleteAll(){
        int numRowsDeleted = entityManager.createQuery("DELETE FROM Student").executeUpdate();

        return numRowsDeleted;
    }
}
