package Day34;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicPaginationTable {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		
		WebDriverWait mywait=new WebDriverWait(driver, Duration.ofSeconds(5000));
		WebElement loginbtn = mywait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@type='submit']")));	
		while((driver.getCurrentUrl().equals("https://demo.opencart.com/admin/index.php"))) {	
			loginbtn.click();		
			Thread.sleep(2000);
		}
//		driver.get("https://admin-demo.nopcommerce.com/");
//		driver.manage().window().maximize();
//		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//		//customer main menu
//		driver.findElement(By.xpath("//div[@class=\"sidebar\"]//li[4]/a[@href=\"#\"]//P[\" Customers \"]")).click();
//		//customer submenu
//		driver.findElement(By.xpath("//div[@class=\"sidebar\"]//li[4]//ul//a[@href=\"/Admin/Customer/List\"]//p[\"Customers\"]")).click();
	}

}
