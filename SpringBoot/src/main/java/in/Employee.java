package in;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("e")
public class Employee {
	
	@Value("1")
	int id;
	@Value("Sam")
	String name;
	@Value("25000")
	double sal;
	
	public void details() {
		System.out.println("hi this is employee method");
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", sal=" + sal + "]";
	}

}


