package Day31;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HndaleAlert {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
//		
//		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
//		Thread.sleep(5000);
//		driver.switchTo().alert().accept();
//		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//*[@id=\"content\"]/div/ul/li[3]/button")).click();
		
		Alert alert=driver.switchTo().alert();
		alert.sendKeys("Tanmay");
		Thread.sleep(5000);
		alert.accept();
		Thread.sleep(5000);
		driver.close();
		
	}

}
