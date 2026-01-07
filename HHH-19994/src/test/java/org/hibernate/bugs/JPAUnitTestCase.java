package org.hibernate.bugs;


import org.hibernate.bugs.model.Bag;
import org.hibernate.bugs.model.Car;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.Root;

/**
 * This template demonstrates how to develop a test case for Hibernate ORM, using the Java Persistence API.
 */
class JPAUnitTestCase {

	private EntityManagerFactory entityManagerFactory;

	@BeforeEach
	void init() {
		entityManagerFactory = Persistence.createEntityManagerFactory( "templatePU" );
	}

	@AfterEach
	void destroy() {
		entityManagerFactory.close();
	}

	// Entities are auto-discovered, so just add them anywhere on class-path
	// Add your tests, using standard JUnit.
	@Test
	void hhh19994Test() throws Exception 
	{
		Car car = getFullCar();

		deleteBag(car.getTrunk().iterator().next().getId());

		car.getTrunk().clear();

		saveCar(car);
		
		// smoke test, assert that no exception has occurred
	}
	
	private Car getFullCar()
	{
		Car car = new Car();
		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			entityManager.persist(car);
			entityManager.getTransaction().commit();
		}
		
		Bag bag = new Bag();
		bag.setCar(car);
		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			entityManager.persist(bag);
			entityManager.getTransaction().commit();
		}
		
		bag = new Bag();
		bag.setCar(car);
		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			entityManager.persist(bag);
			entityManager.getTransaction().commit();
		}

		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			return entityManager.find(Car.class, car.getId());
		}
	}
	
	private void saveCar(Car car)
	{
		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			entityManager.merge(car);
			entityManager.getTransaction().commit();
		}
	}
	
	private void deleteBag(String id)
	{
		// simulate springs @Transaction
		try (EntityManager entityManager = entityManagerFactory.createEntityManager()) 
		{
			entityManager.getTransaction().begin();
			final CriteriaBuilder cb = entityManager.getCriteriaBuilder();
			final CriteriaDelete<Bag> deleteQuery = cb.createCriteriaDelete(Bag.class);
			final Root<Bag> bag = deleteQuery.from(Bag.class);
		
			deleteQuery.where(cb.equal(bag.get(Bag.PROPERTY_ID), id));
		
			entityManager.createQuery(deleteQuery).executeUpdate();
			
			entityManager.getTransaction().commit();
		}
	}
}
