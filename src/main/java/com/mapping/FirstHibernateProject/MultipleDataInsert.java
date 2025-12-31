package com.mapping.FirstHibernateProject;

import java.util.ArrayList;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.FirstHibernateProject.Utility.Hibernate;
import com.mapping.FirstHibernateProject.entity.Student;

public class MultipleDataInsert {

	public static void main(String[] args) {
	
		   Student std1 = new Student();
		   std1.setId(110);
		   std1.setName("Vinay");
		   std1.setZipcode(111111);
		
		   Student std2 = new Student();
		   std2.setId(120);
		   std2.setName("Virat");
		   std2.setZipcode(222222);	
		   
		   Student std3 = new Student();
		   std3.setId(130);
		   std3.setName("Rahul");
		   std3.setZipcode(333333);	
		
		   ArrayList<Student> stdLi = new ArrayList<Student>();
		   stdLi.add(std1);
		   stdLi.add(std2);
		   stdLi.add(std3);
		   
			SessionFactory sf =Hibernate.getSessionFactory();
			//.2
			Session sc =sf.openSession();
			//.3
			//Transaction tran =sc.beginTransaction();
			//.4
		  /// sc.persist(std1);
		   //.5
			//tran.commit();
//		   sc.close();	
		  
		   for(Student studData:stdLi){
		     Transaction tran =sc.beginTransaction();  
			    sc.persist(studData);
			   tran.commit();
		   }
		   sc.close();   
	}
}
