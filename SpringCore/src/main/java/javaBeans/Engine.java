package javaBeans;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.PropertySource;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@Getter
@Setter
@PropertySource("classpath:car.properties")
public class Engine {
	
	@Value("${car.engine.cc}")
	private double cc;
	
	@Value("${car.engine.type}")
	private String type;
}
