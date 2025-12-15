package org.example.model.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

@Entity
public class Car extends BaseEntity
{
	public static final String PROPERTY_TRUNK = "trunk";
	
	@OneToMany(fetch = FetchType.LAZY, mappedBy = Bag.PROPERTY_CAR)
	private final Set<Bag> trunk = new HashSet<>();

	public Set<Bag> getTrunk() 
	{
		return trunk;
	}
}
