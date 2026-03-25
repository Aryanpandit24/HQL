package com.klu.S1LEHQL;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Retrieve {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		
		Transaction tx = s.beginTransaction();
		
		String x = "from Student";
				Query<Student> q = s.createQuery(x, Student.class);
				
				List<Student> li = q.list();
				
				for(Student s1 : li ) {
					   System.out.println(s1.getSid()+" "+s1.getSname());
				}
				
		tx.commit();
		s.close();
		sf.close();
	}

}
