package Day45;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;
import static org.testng.Assert.fail;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo {
	private static final String dataProvider = null;
	WebDriver driver;
	@BeforeClass
	void setup()
	{
		//
		driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(dataProvider ="dp")
	void testlogin(String email,String psw) throws InterruptedException
	{
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/login");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(psw);
		driver.findElement(By.xpath("//input[@value='Login']")).click();
		Thread.sleep(1000);
		boolean status=driver.findElement(By.xpath("//h2[normalize-space()='My Account']")).isDisplayed();
		if(status==true)
		{
			driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']")).click();
			Assert.assertTrue(true);
		}
		else
		{
			Assert.fail();
		}
		
	}
	void teardown()
	{
		driver.quit();
	}
	@DataProvider(name="dp" ,indices= {1,2})
	Object dataprovider()
	{
		Object data[][] ={ {"tanm@gmail.com","sdsd"},
				{"xyz@gmail.com","abc"},
		        {"john@gmail.com", "test@123"}
			
		};
		return data;
	}

}
