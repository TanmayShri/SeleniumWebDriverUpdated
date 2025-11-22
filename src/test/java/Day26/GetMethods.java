package Day26;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetMethods {
	public static void main(String args[]) throws InterruptedException
	{
		ChromeDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		Thread.sleep(5000);
	    System.out.println(driver.getTitle());	
	    System.out.println(driver.getCurrentUrl());
	    System.out.print(driver.getPageSource());
	   // System.out.println(driver.getWindowHandle());
	    
	    driver.findElement(By.linkText("OrangeHRM, Inc")).click();
	    Set<String> windowhandles=driver.getWindowHandles();
	    System.out.println(windowhandles);
	   // driver.close();
	    driver.quit();
	
	}
	

}
