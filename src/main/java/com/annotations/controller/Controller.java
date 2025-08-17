package com.annotations.controller;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.annotations.dto.Bike;

public class Controller {

    public static void main(String[] args) {
        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("dev");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
        EntityTransaction  entityTransaction= entityManager.getTransaction();
    
        Bike bike = new Bike();
        
        bike.setBrand("tcs");
        bike.setColor("red");
        bike.setCost(55567);
        bike.setEmail("chinnakotla112@example.com"); // Changed to valid email
        
        entityTransaction.begin();
        entityManager.persist(bike);
        entityTransaction.commit();

        entityManager.close();
        entityManagerFactory.close();
	}
}