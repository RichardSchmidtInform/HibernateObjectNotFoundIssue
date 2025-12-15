package org.example.dao.impl;

import org.example.dao.CarDao;
import org.example.model.entities.BaseEntity;
import org.example.model.entities.Car;
import org.springframework.stereotype.Repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@Repository
public class CarDaoImpl extends BaseDao implements CarDao 
{

	@Override
	public Car create() 
	{
		return new Car();
	}
	
	@Override
	public Car load(String id)
	{
		CriteriaBuilder cb = getSession().getCriteriaBuilder();
		CriteriaQuery<Car> query = cb.createQuery(Car.class);
		Root<Car> car = query.from(Car.class);
		car.fetch(Car.PROPERTY_TRUNK);
		
		query.select(car).where(cb.equal(car.get(BaseEntity.PROPERTY_ID), id));
		
		return getSession().createQuery(query).uniqueResult();
	}

	@Override
	public void delete(String id) 
	{
		CriteriaBuilder cb = getSession().getCriteriaBuilder();
		CriteriaDelete<Car> query = cb.createCriteriaDelete(Car.class);
		Root<Car> car = query.from(Car.class);
		
		query.where(cb.equal(car.get(BaseEntity.PROPERTY_ID), id));
		
		getSession().createMutationQuery(query).executeUpdate();
	}

	@Override
	public Car persist(Car car) 
	{
		getSession().persist(car);
		return car;
	}

	@Override
	public Car merge(Car car) 
	{
		return getSession().merge(car);
	}
}
