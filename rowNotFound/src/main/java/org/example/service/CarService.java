package org.example.service;

import org.example.model.entities.Car;

public interface CarService 
{
	Car create();
	
	void delete(String id);
	
	Car persist(Car car);
	
	Car merge(Car car);
	
	Car load(String id);
}
