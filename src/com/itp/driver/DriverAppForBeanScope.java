package com.itp.driver;

import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.itp.model.Car;
import com.itp.model.Gear;

public class DriverAppForBeanScope {

  public static void main(String[] args) {
//    ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext("resources/myconfigs.xml");
//    System.out.println("Hi");
//    Gear gear2=beanFactory.getBean("gear", Gear.class);
//    Gear gear3=beanFactory.getBean("gear", Gear.class);
//    System.out.println(gear2==gear3);  //true
//    System.out.println(gear2);
    ClassPathXmlApplicationContext beanFactory = new ClassPathXmlApplicationContext(
        "resources/application-context.xml");

    System.out.println("Hi");

    // Prototype scope test
    Gear gear2 = beanFactory.getBean("gear", Gear.class);
    Gear gear3 = beanFactory.getBean("gear", Gear.class);
    System.out.println(gear2 == gear3); // false
    System.out.println(gear2);

    beanFactory.close();

  }

}