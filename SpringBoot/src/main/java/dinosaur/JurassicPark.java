package dinosaur;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("Park")
public class JurassicPark {
	
	@Autowired
	private Dinosaur dinosaur;
	
	public void getDinosaurSound() {
		dinosaur.sound();
	}
	
	

}
