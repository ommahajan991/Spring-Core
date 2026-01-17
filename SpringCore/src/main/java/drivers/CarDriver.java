package drivers;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.AbstractApplicationContext;

import config.AppConfig;
import javaBeans.Car;

public class CarDriver {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

		Car car = context.getBean(Car.class);
		System.out.println("Car Brand : "+car.getBrand());
		System.out.println("Car Model : "+car.getModel());
		System.out.println("Price Range : "+car.getPriceRange());
		System.out.println("Tyres : "+car.getTyres());
		System.out.println("Engine cc : "+ car.getEngine().getCc());
		System.out.println("Engine Type : "+car.getEngine().getType());
	}
}