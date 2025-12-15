package org.example.dao.impl;

import org.example.dao.BagDao;
import org.example.model.entities.Bag;
import org.example.model.entities.BaseEntity;
import org.springframework.stereotype.Repository;

import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaDelete;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;

@Repository
public class BagDaoImpl extends BaseDao implements BagDao
{

	@Override
	public Bag create() 
	{
		return new Bag();
	}
	
	@Override
	public Bag load(String id)
	{
		CriteriaBuilder cb = getSession().getCriteriaBuilder();
		CriteriaQuery<Bag> query = cb.createQuery(Bag.class);
		Root<Bag> bag = query.from(Bag.class);
		
		query.select(bag).where(cb.equal(bag.get(BaseEntity.PROPERTY_ID), id));
		
		return getSession().createQuery(query).uniqueResult();
	}

	@Override
	public void delete(String id) 
	{
		CriteriaBuilder cb = getSession().getCriteriaBuilder();
		CriteriaDelete<Bag> query = cb.createCriteriaDelete(Bag.class);
		Root<Bag> bag = query.from(Bag.class);
		
		query.where(cb.equal(bag.get(BaseEntity.PROPERTY_ID), id));
		
		getSession().createMutationQuery(query).executeUpdate();
	}

	@Override
	public Bag persist(Bag bag) 
	{
		getSession().persist(bag);
		return bag;
	}

	@Override
	public Bag merge(Bag bag) 
	{
		return getSession().merge(bag);
	}

}
