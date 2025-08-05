package hasarelationship;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {
	public static void main(String[] args) {
		ApplicationContext context = new AnnotationConfigApplicationContext(BookConfig.class);
		Library l = (Library) context.getBean("l");
		System.out.println(l);
	}
}
