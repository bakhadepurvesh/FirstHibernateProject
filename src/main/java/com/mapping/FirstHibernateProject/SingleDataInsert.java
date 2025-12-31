package com.mapping.FirstHibernateProject;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.mapping.FirstHibernateProject.Utility.Hibernate;
import com.mapping.FirstHibernateProject.entity.Student;

public class SingleDataInsert {

	public static void main(String[] args) {

		Student sc = new Student();
		sc.setId(101);
		sc.setName("Purvesh");
		sc.setZipcode(123456);

		// 1.sessionFactory
		SessionFactory fs = Hibernate.getSessionFactory();

		// 2.session
		Session session = fs.openSession();

		// 3.Transaction
		Transaction tran = session.beginTransaction();

		// 4.persist
		session.persist(sc);
    
		// 5.commit
		tran.commit();

	    session.close();	
	}

}
