package Day42;
import org.testng.annotations.Test;
public class FirstTestCasse {
	@Test(priority=1)
	void openapp()
	{
		System.out.println("Opening Application");
	}
	@Test(priority=2)
	void login()
	{
		System.out.println("login application");
	}
	@Test(priority=3)
	void logout()
	{
		System.out.println("logout application");
	}

}
