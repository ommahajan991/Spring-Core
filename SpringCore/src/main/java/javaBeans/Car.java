package javaBeans;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;

@Component("my_car")
@Getter
@Setter
@PropertySource("classpath:car.properties")
public class Car {

	@Value("${car.brand}")
	private String brand;

	@Value("${car.model}")
	private String model;

	@Value("${car.tyres}")
	private List<String> tyres;

	@Value("#{${car.priceRange}}")
	private Map<String, String> priceRange;

	/**
	 * This statement is used to stop lombok from generating the setter method for a
	 * field or an entire class
	@Setter(AccessLevel.NONE)
	 **/
	
	@Autowired
	private Engine engine;

	/**
	 * Setter Injection We must call this setter to do Dependency Injection using setter
	 **/
	public void setEngine(Engine engine) {
		this.engine = engine;
	}

	/** Constructor Injection **/
	Car(Engine engine) {
		this.engine = engine;
	}

	public void run() {
		System.out.println("Car Is Running");
	}
}