package com.jsp.HMS.DAO;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class JpaUtil {
	
	/*
	 * create a method that loads persistence.xml file
	 * and return EntityManager object
	 * Because it is needed in all DAO class to perform DB operations.
	 */

	public static EntityManager getEntityManager() {
		EntityManagerFactory factory = Persistence.createEntityManagerFactory("dev");
		EntityManager manager = factory.createEntityManager();
		return manager;
	}
}
