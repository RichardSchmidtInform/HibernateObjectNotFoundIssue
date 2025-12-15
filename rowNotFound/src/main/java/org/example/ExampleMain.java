package org.example;

import org.example.model.entities.Bag;
import org.example.model.entities.Car;
import org.example.service.BagService;
import org.example.service.CarService;
import org.springframework.context.event.ContextStartedEvent;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class ExampleMain 
{
	private ClassPathXmlApplicationContext context;
	private BagService bagService;
	private CarService carService;
	
	public static void main(String[] args) throws Exception
	{
		ExampleMain instance = new ExampleMain();
		
		instance.initSpring();
		instance.test();
		
		System.out.println("Everything is fine");
	}
	
	public void test()
	{
		Car car = getFullCar();
		
		deleteBag(car.getTrunk().iterator().next().getId());
		
		car.getTrunk().clear();
		
		saveCar(car);
	}
	
	private Car getFullCar()
	{
		Car car = carService.create();
		carService.persist(car);
		
		Bag bag = bagService.create();
		bag.setCar(car);
		bagService.persist(bag);
		
		bag = bagService.create();
		bag.setCar(car);
		bagService.persist(bag);
		
		return carService.load(car.getId());
	}
	
	private void saveCar(Car car)
	{
		carService.merge(car);
	}
	
	private void deleteBag(String id)
	{
		bagService.delete(id);
	}
	
	public void initSpring() throws Exception
	{
		context = new ClassPathXmlApplicationContext(getSpringConfigurationFile());
		context.setId(getClass().getSimpleName());
		context.publishEvent(new ContextStartedEvent(context));
		
		bagService = context.getBean(BagService.class);
		carService = context.getBean(CarService.class);
	}
	
	private String getSpringConfigurationFile()
	{
		return "spring.xml";
	}
}
