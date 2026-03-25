package com.klu.S1LEHQL;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;



public class Updation {

	public static void main(String[] args) {
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		
		Transaction tx = s.beginTransaction();
		
		String x = "update Student s set s.sname =:nm where s.sid =:id";
				Query<Student> q = s.createQuery(x);
				q.setParameter("nm", "ABC");
				q.setParameter("id", 1);
				q.executeUpdate();
				
		
		
		tx.commit();
		s.close();
		sf.close();
	}

}