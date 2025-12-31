package com.mapping.FirstHibernateProject;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.FirstHibernateProject.Utility.Hibernate;
import com.mapping.FirstHibernateProject.entity.Student;

public class GetMultipleData {

	public static void main(String[] args) {
//.1
		SessionFactory fs = Hibernate.getSessionFactory();
//.2		
		Session sc = fs.openSession();
//.3	        
		Transaction tran = sc.beginTransaction();
//.4	       
// get all the data method is not present in the session method or any method 
		List<Student> list = sc.createNativeQuery("select * from  student", Student.class)
				.getResultList();
		
        System.out.println("All Data :"+list.toString());
        
		 tran.commit();
		 sc.close();
	}

}
