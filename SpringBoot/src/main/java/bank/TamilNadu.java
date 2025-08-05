package bank;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component("t")
public class TamilNadu {
 
	@Autowired
	private Bank b ;
	
	public void getBalance() {
		b.balance();
	}
}
