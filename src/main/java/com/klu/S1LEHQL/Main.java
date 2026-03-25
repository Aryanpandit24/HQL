package com.klu.S1LEHQL;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		
		Transaction tx = s.beginTransaction();
		
		Student e1 = new Student();
		e1.setSid(1);
		e1.setSname("Aryan");
		s.persist(e1);
		System.out.println("Inserted");
		
    //		Student e2 = new Student();
		
		  
		
	   tx.commit();
		s.close();
		sf.close();
	}

}
