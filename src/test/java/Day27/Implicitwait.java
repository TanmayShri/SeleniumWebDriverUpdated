package Day27;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Implicitwait {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		//Explicit wait
//		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(5000));
//		
//		WebElement username=mywait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@placeholder='Username']")));
//		
		
		
		//Implicit wait
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
//		
//		driver.findElement(By.xpath("//input[@placeholder='Username']")).sendKeys("Admin");
//		 
		
		driver.close();
		
	}

}
