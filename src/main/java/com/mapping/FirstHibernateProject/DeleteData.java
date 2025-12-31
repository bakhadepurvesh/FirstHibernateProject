package com.mapping.FirstHibernateProject;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.FirstHibernateProject.Utility.Hibernate;
import com.mapping.FirstHibernateProject.entity.Student;

public class DeleteData {

	public static void main(String[] args) {

	   int id =120;
        
	    SessionFactory factory= Hibernate.getSessionFactory();
		
	    Session session = factory.openSession();
	   
	   Transaction tran =session.beginTransaction();
	   Student student =session.find(Student.class,id);
	   session.remove(student);
	   tran.commit();
	   session.close();
	}

}


// SessionFactory 
// Session
//Transaction
// predefined method aahe for the delete -> remove()
// remove(Object) pahije 
//



