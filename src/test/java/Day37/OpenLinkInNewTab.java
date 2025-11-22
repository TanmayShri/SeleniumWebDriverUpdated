package Day37;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class OpenLinkInNewTab {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		WebElement regLink=driver.findElement(By.xpath("//a[text()='Register']"));
		Actions act=new Actions(driver);
		
		//Control+Reg Link
		act.keyDown(Keys.CONTROL).click(regLink).keyUp(Keys.CONTROL).perform();
		
		//Switching to Rgistration page
		List<String> winhandle=new ArrayList(driver.getWindowHandles());
		//Registration
		driver.switchTo().window(winhandle.get(1));
		driver.findElement(By.xpath("//input[@id='FirstName']")).sendKeys("John KENEDY");
		//Home Page
		
		driver.switchTo().window(winhandle.get(0));
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("TShirts");
		
		
	}

}
