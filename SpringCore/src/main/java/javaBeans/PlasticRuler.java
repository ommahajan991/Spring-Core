package javaBeans;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Primary
@Component
public class PlasticRuler implements Ruler {

	@Override
	public void measure() {
		System.out.println("MEasuring by Plastic Ruler");
	}
}
