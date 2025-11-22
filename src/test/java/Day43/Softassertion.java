package Day43;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
public class Softassertion {
	@Test
	void test()
	{
		SoftAssert as=new SoftAssert();
		as.assertEquals("Tanmay", "Tanay");
		
	
		System.out.println("after assert execution");
	
	}
	

}
