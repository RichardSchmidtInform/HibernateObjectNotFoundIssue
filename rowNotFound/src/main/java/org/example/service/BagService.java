package org.example.service;

import org.example.model.entities.Bag;

public interface BagService 
{
	Bag create();
	
	void delete(String id);
	
	Bag persist(Bag bag);
	
	Bag merge(Bag bag);
	
	Bag load(String id);
}
