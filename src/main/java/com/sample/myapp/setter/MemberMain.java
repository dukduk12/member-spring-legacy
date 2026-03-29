package com.sample.myapp.setter;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.GenericXmlApplicationContext;

public class MemberMain {

	public static void main(String[] args) {
		AbstractApplicationContext context = new GenericXmlApplicationContext("application-setter-config.xml");
		MemberController controller = context.getBean(MemberController.class);
		controller.printInfo();
		context.close();
	}
}