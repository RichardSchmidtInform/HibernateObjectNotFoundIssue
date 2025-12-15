package org.example.service.impl;

import org.example.dao.BagDao;
import org.example.model.entities.Bag;
import org.example.service.BagService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class BagServiceImpl implements BagService
{

	@Autowired
	private BagDao dao;
	
	@Override
	public Bag create() 
	{
		return dao.create();
	}

	@Override
	public void delete(String id) 
	{
		dao.delete(id);
	}

	@Override
	public Bag persist(Bag bag) 
	{
		return dao.persist(bag);
	}

	@Override
	public Bag merge(Bag bag) 
	{
		return dao.merge(bag);
	}

	@Override
	public Bag load(String id) 
	{
		return dao.load(id);
	}
}
