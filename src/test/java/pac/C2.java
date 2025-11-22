package pac;

import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class C2 {
	@Test
	void xyz()
	{
		System.out.println("inside xyz");
	}
	@AfterTest
	void at()
	{
		System.out.println("after test");
	}
	

}
