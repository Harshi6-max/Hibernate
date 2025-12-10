package com.kodnest.secondHibernate2;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App {

    public static void main( String[] args ) {
    	Scanner scan = new Scanner(System.in);
    	System.out.println("Enter name,email,marks");
    	Student s1 = new Student(scan.next(),scan.nextInt(),scan.next());
    	
    	//7-steps
    	
    	//STEP1-load the configuration to file
    	Configuration configuration = new Configuration();
    	configuration.configure("hibernate.cfg.xml");
    	
    	//STEP2-create session factory
    	SessionFactory sessionFactory = configuration.buildSessionFactory();
    	
    	//STEP3-open Session
    	Session session = sessionFactory.openSession();
    	
    	//STEP4-begin transaction
    	Transaction transaction = session.beginTransaction();
    	
    	//STEP5-perform operation
    	session.persist(s1);
    	
    	//STEP6-commit transaction
    	transaction.commit();
    	
    
   
    	//STEP7:close session and session factory
    	sessionFactory.close();
    	session.close();
    	
    	
    }

}