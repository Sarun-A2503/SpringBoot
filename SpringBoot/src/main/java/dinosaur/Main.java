package dinosaur;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
          ApplicationContext context = new AnnotationConfigApplicationContext(Config.class);
         JurassicPark js = (JurassicPark) context.getBean("Park");
        js.getDinosaurSound();
	}

}
