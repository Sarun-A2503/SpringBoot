package dinosaur;

import org.springframework.stereotype.Component;

@Component
public class Trex implements Dinosaur {
	public void sound() {
		System.out.println("Trex sound cooed");
	}
}
