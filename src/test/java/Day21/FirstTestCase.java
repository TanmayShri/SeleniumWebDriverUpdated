package Day21;

import org.openqa.selenium.chrome.ChromeDriver;

public class FirstTestCase {
	public static void main(String args[])
	{
		ChromeDriver driver =new ChromeDriver();
		
		driver.get("https://www.opencart.com/index.php?route=cms/demo");
		String actualtitle=driver.getTitle();
		System.out.println(actualtitle);
		if(actualtitle.equals("OpenCart - Demo"))
		{
			System.out.println("Test passed");
		}
		else
		{
			System.out.println("Test failed");
		}
	driver.close();
	}
	 
}
