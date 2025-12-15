package org.example.model.entities;

import org.hibernate.annotations.Fetch;
import org.hibernate.annotations.FetchMode;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Bag extends BaseEntity
{
	public static final String PROPERTY_CAR = "car";
	
	@ManyToOne(fetch = FetchType.LAZY)
	@Fetch(FetchMode.SELECT)
	@JoinColumn(name = "accessObjectId")
	private Car car;
	
	public Car getCar()
	{
		return car;
	}
	
	public void setCar(Car car)
	{
		this.car = car;
	}
}
