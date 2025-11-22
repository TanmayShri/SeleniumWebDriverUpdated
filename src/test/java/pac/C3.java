package pac;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class C3 {
	@Test
	void pqr()
	{
		System.out.println("inside pqr");
	}
	@BeforeSuite
	void bs()
	{
		System.out.println("before suite");
	}
	@AfterSuite
	void as()
	{
		System.out.println("after suite");
	}
	@BeforeClass
	void bc()
	{
		System.out.println("before class");
		
	}
	@AfterClass
	void ac()
	{
		System.out.println("after class");
	}

}
