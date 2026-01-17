package drivers;

import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import beansInitialize.beanLifeCycle;

public class lifeCycleDriver {
	
	public static void main(String[] args) {
		
		ConfigurableApplicationContext context = new ClassPathXmlApplicationContext("config.xml");
		beanLifeCycle l1 = context.getBean(beanLifeCycle.class);
		l1.test();
		context.close();
		System.out.println("Destroyed");
	}
}