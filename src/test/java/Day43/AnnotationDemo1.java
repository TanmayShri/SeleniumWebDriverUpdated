package Day43;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class AnnotationDemo1 {
	@BeforeMethod
	void login() 
	{
		System.out.println("inside login");
	}
	@AfterMethod
	void logout()
	{
		System.out.println("inside logout");
	}
	@Test(priority=1)
	void search()
	{
		System.out.println("inside search");
	}
	@Test(priority=2)
	void advsearch()
	{
		System.out.println("inside adv search");
	}

}
