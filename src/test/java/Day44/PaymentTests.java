package Day44;

import org.testng.annotations.Test;

public class PaymentTests {
	@Test(priority=1,groups= {"regression","sanity","functional"})
	void paymentinRupees1()
	{
		System.out.println("payment in rupees....");
		
	}
	@Test(priority=1,groups= {"regression","sanity","functional"})
	void paymentinDollers()
	{
		System.out.println("payment in dollars....");
	}

}
