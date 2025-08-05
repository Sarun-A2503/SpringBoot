package dinosaur;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Godzilla implements Dinosaur {
	
	public void sound() {
		System.out.println("Godzilla sound Skreeeonk");
	}

}

