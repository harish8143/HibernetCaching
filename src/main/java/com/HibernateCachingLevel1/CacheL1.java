package com.HibernateCachingLevel1;

import org.hibernate.Session;

import com.AlienTableDB.Alien;
import com.SessionObject.SessionCreator;

public class CacheL1 {
	public static void main (String[]args) {
		Alien a =new Alien();
		
		
		Session session =SessionCreator.getSession();
		System.out.println("Session Created Sucessfull..");
		session.beginTransaction();
		Alien q=session.get(Alien.class, 101);
		System.out.println(q);
		Alien q1=session.get(Alien.class, 101);
		System.out.println(q1);
		
		session.getTransaction().commit();
		session.close();
		
	}

}
