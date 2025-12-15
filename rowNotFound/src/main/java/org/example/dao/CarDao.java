package org.example.dao;

import org.example.model.entities.Car;

public interface CarDao 
{
	Car create();
	
	void delete(String id);
	
	Car persist(Car car);
	
	Car merge(Car car);
	
	Car load(String id);
}
