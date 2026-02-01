package com.itp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;

import com.itp.model.Car;
import com.itp.model.Engine;
import com.itp.model.Gear;

@Configuration
@ComponentScan(basePackages = "com.itp.model")

public class BeanConfig {

	@Bean(name="e1")
	@Scope("prototype")
	public Engine getEngineUsingConstructor()
	{
		Engine engine=new Engine(2.2,2200,"Tata","EV");
		return engine;
	}
	
	@Bean(name="g1")
	@Scope("prototype")
	public Gear getGearUsingConstructor()
	{
		Gear gear=new Gear(18,"Volvo","Automatice");
		return gear;
	}
	@Bean(name="e2")
	@Scope("prototype")
	public Engine getEngineUsingSetter()
	{
		Engine engine=new Engine();
		engine.setEngineCapacity(2.5);
		engine.setEngineMfgName("Mahindra");
		engine.setEngineType("EV");
		engine.setTorque(2500);
		return engine;
	}
	
	@Bean(name="c1")
	@Scope("prototype")
	public Car getCarUsingConstructor()
	{
		Car car=new Car("Thar","Mahindra",200.0,"Black");
		return car;
	}
}