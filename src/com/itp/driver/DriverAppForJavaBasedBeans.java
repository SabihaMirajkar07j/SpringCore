
package com.itp.driver;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.itp.config.BeanConfig;
import com.itp.model.Car;
import com.itp.model.Engine;

public class DriverAppForJavaBasedBeans {

	public static void main(String[] args) {
		ApplicationContext beanFactory = new AnnotationConfigApplicationContext(BeanConfig.class);
		
		Engine engine1=beanFactory.getBean("e1",Engine.class);
		Engine engine3=beanFactory.getBean("e1",Engine.class);
		System.out.println(engine1==engine3);
		
		Engine engine2=beanFactory.getBean("e2",Engine.class);
		System.out.println(engine2);
		
		Car car1=beanFactory.getBean("c1",Car.class);
		System.out.println(car1);
	
	}

}
