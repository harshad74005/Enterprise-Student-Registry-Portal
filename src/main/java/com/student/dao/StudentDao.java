package com.student.dao;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import com.student.dto.StudentDto; // Exact small case import fix

public class StudentDao { // Exact matching with StudentDao.java

    EntityManagerFactory emf = Persistence.createEntityManagerFactory("Harshad");
    EntityManager em = emf.createEntityManager();    
    EntityTransaction et = em.getTransaction();
    
    public void insertStudent(StudentDto s) {
        et.begin();
        em.persist(s);
        et.commit();
        System.out.println("Student Successfully inserted");
    }
    
    public List<StudentDto> fetchall() {
        Query q = em.createQuery("select s from StudentDto s");
        List<StudentDto> list = q.getResultList();
        return list;
    }

    public void deleteStudent(int id) {
        StudentDto s = em.find(StudentDto.class, id);
        if(s != null) {
            et.begin();
            em.remove(s);
            et.commit();
            System.out.println("Student deleted successfully...");
        } else {
            System.out.println("Student with ID " + id + " not found!");
        }
    }
}