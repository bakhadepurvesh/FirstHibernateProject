package com.mapping.FirstHibernateProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.FirstHibernateProject.Utility.Hibernate;
import com.mapping.FirstHibernateProject.entity.Student;

public class GetSingleData {

	public static void main(String[] args) {
		
		 SessionFactory fs =Hibernate.getSessionFactory();
		 
		  Session sc = fs.openSession();
		  
		   Transaction tran =sc.beginTransaction();
		  
		    Student std = sc.find(Student.class, 130);
		   System.out.println("Student Data :"+std.toString());
		
		   tran.commit();
		   sc.close();
	}
	
}
