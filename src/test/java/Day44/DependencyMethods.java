package Day44;

import org.testng.Assert;
import org.testng.annotations.Test;

public class DependencyMethods {
	@Test(priority=1)
	void openapp()
	{
		Assert.assertEquals("Tanmay", "Tamay");
		System.out.println("Open application");
	}
	@Test(priority=2 ,dependsOnMethods={"openapp"})
	void loginapp()
	{
		Assert.assertTrue(true);
	}
	@Test(priority=3, dependsOnMethods= {"loginapp"})
	void search()
	{
		Assert.assertTrue(true);
	}
	@Test(priority=4)
	void advsearch()
	{
		Assert.assertTrue(true);
	}
	@Test(priority=5)
	void logout()
	{
		Assert.assertTrue(true);
	}

}
