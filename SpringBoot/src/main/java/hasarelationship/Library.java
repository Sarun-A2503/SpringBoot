package hasarelationship;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("l")
public class Library {
	
	@Value("nehru library")
	String name;
	@Value("chennai")
	String loc;
	@Value("25000")
	int noofBooks;
	@Value("9025216224")
	long contact;
	
	@Autowired
	Book book;

	@Override
	public String toString() {
		return "Library [name=" + name + ", loc=" + loc + ", noofBooks=" + noofBooks + ", contact=" + contact
				+ ", book=" + book + "]";
	}
}
