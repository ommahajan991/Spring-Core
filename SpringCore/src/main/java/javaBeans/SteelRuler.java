package javaBeans;

import org.springframework.stereotype.Component;

@Component
public class SteelRuler implements Ruler {

	@Override
	public void measure() {
		System.out.println("Measuring by Steel Ruler");
	}
}
