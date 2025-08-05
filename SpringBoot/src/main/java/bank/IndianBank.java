package bank;

import org.springframework.stereotype.Component;

@Component
public class IndianBank implements Bank {
	
      public void balance() {
    	  System.out.println("Balance is 5200");
      }
}
