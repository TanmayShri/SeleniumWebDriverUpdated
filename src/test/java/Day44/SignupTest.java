package Day44;

import org.testng.annotations.Test;

public class SignupTest {
	@Test(priority=1 ,groups="regression")
	void signupByemail()
	{
		System.out.println("this is signup by email....");
	}
	@Test(priority=1 ,groups="regression")
	void signupByfacebook()
	{
		System.out.println("this is signup by facebook....");
	}
	@Test(priority=1 ,groups="regression")
	void signuptwitter()
	{
		System.out.println("this is signup by twitter....");
	}

}
