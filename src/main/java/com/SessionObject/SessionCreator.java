package com.SessionObject;

import org.hibernate.Session;
import org.hibernate.cfg.Configuration;

import com.AlienTableDB.Alien;

public class SessionCreator {
	public static Session session =null;
	public static Session getSession() {
		if(session==null) {
			Configuration config=new Configuration ();
			config.configure();
			System.out.println("Configuration Sucessfull...");
			config.addAnnotatedClass(Alien.class);
			 session =config.buildSessionFactory().openSession();
		}
		return session;
		
	}

}
