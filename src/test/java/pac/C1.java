package pac;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class C1 {
	@Test
	void abc()
	{
		System.out.println("inside abc");
	}
	@BeforeTest
	void bt()
	{
		System.out.println("before test");
	}

}
