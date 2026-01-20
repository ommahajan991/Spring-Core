package javaBeans;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
/*
 * @Component Marks a class as a Spring-managed bean. 
 * Any class annotated with @Component will be automatically detected and instantiated by Spring during the component scan. 
 * It is a generic stereotype annotation used for any Spring-managed class (logic, helper, etc.).
 */
@Getter
@Setter
public class Compass {

	@Autowired
	@Qualifier("plasticRuler")
	/*
	 * This tells Spring to automatically inject (provide) dependencies into a class. 
	 * You don't need to manually write code to create objects; 
	 * Spring will figure out what to inject and where. 
	 * It works on fields, constructors, and setter methods. 
	 * Spring will search for the correct bean and inject it where needed.
	 */
	private Ruler ruler;
}
