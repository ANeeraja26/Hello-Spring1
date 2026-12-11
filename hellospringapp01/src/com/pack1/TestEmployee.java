package com.pack1;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestEmployee {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		ApplicationContext context=new ClassPathXmlApplicationContext("beans.xml");
		
		Employee emp1=(Employee)context.getBean("emp");
		
		System.out.println(emp1.getAge());
		System.out.println(emp1.getEid());
		System.out.println(emp1.getEname());
		
		
		
		
//		Employee emp1=new Employee();
//		emp1.setAge(18);
//		emp1.setEid(100);
//		emp1.setEname("Neeraja");
//		
//		System.out.println(emp1.getAge());
//		System.out.println(emp1.getEid());
//		System.out.println(emp1.getEname());
//		
		
		
		
		
	}

}
