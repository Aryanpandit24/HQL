package com.klu.S1LEHQL;

import java.util.List;

import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Delete {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");
		
		SessionFactory sf = cfg.buildSessionFactory();
		Session s = sf.openSession();
		
		Transaction tx = s.beginTransaction();
		
		String x = "delete from Student e where e.sid =:id";
				Query<Student> q = s.createQuery(x);
				  q.setParameter("id", 1);
				   
				   q.executeUpdate();
				   System.out.println("deleted successfu;;y");
				
				
		tx.commit();
		s.close();
		sf.close();
	}

}
