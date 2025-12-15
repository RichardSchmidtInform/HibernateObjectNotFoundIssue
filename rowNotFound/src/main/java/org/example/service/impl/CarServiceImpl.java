package org.example.service.impl;

import org.example.dao.CarDao;
import org.example.model.entities.Car;
import org.example.service.CarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CarServiceImpl implements CarService
{

	@Autowired
	private CarDao dao;
	
	@Override
	public Car create() 
	{
		return dao.create();
	}

	@Override
	public void delete(String id) 
	{
		dao.delete(id);
	}

	@Override
	public Car persist(Car car) 
	{
		return dao.persist(car);
	}

	@Override
	public Car merge(Car car) 
	{
		return dao.merge(car);
	}

	@Override
	public Car load(String id) 
	{
		return dao.load(id);
	}
	
}
