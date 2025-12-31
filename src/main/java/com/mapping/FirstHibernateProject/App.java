package com.mapping.FirstHibernateProject;

import com.mapping.FirstHibernateProject.Utility.Hibernate;

public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        Hibernate.getSessionFactory();
    }
}
