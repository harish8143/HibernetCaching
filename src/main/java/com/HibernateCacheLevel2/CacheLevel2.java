package com.HibernateCacheLevel2;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import com.AlienTableDB.Alien;


public class CacheLevel2 {
	public static void main (String[]args) {
		Alien a =new Alien();
		
		Configuration config =new Configuration();
		config.configure("hibernate.cfg.xml");
		System.out.println("T");
		config.addAnnotatedClass(Alien.class);
		SessionFactory sf=config.buildSessionFactory();
		
		Session session1=sf.openSession();
		System.out.println("This is S1");
		session1.beginTransaction();
		Alien q=session1.load(Alien.class, 101);
		System.out.println(q);
		session1.getTransaction().commit();
		session1.close();
		
	
		Session session2 =sf.openSession();
		System.out.println("This is S2");
		session2.beginTransaction();
		Alien q1=session2.load(Alien.class, 101);
		System.out.println(q1);
		session2.getTransaction().commit();
		session2 .close();
		
	}

}
