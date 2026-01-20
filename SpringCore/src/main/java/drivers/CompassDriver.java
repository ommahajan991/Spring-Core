package drivers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import config.AppConfig;
import javaBeans.Compass;
import javaBeans.Demo;

public class CompassDriver {

	public static void main(String[] args) {

		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		Compass compass = context.getBean(Compass.class);
		System.out.println(compass.getRuler());
		
		compass.getRuler().measure();
		
		Demo demo = context.getBean(Demo.class);
		System.out.println(context.getBean(Demo.class));
		System.out.println(context.getBean(Demo.class));
		System.out.println(context.getBean(Demo.class));
	}
}