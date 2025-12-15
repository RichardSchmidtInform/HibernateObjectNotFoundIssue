package org.example.dao;

import org.example.model.entities.Bag;

public interface BagDao 
{
	Bag create();
	
	void delete(String id);
	
	Bag persist(Bag bag);
	
	Bag merge(Bag bag);
	
	Bag load(String id);
}
