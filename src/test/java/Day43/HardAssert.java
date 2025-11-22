package Day43;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardAssert {
	@Test
	void test()
	{
	    Assert.assertEquals("abc", "abc");
		//Assert.assertEquals("abc", 123);
		
		//Assert.assertNotEquals("abc",123);
		//Assert.assertTrue(true);
		//Assert.assertTrue(false);
		//Assert.assertTrue(1==1);
		//Assert.assertFalse(1==2);
		//Assert.fail();
	}

}
