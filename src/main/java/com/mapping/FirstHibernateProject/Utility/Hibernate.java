package com.mapping.FirstHibernateProject.Utility;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class Hibernate {

	// used the singlton package 

	// constructor private 	
	private Hibernate() {
		
	}
	
	//create the inilized the variable
   public static SessionFactory sessionFactory;	
	
	// static method created 
	public static SessionFactory getSessionFactory() {
		
		if(sessionFactory == null) {
	      sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory(); 
		}
		return sessionFactory;
		
	}	
}
