package Day30;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class HandlingCheckboxes {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id=\"sunday\"]")).click();
		System.out.println(driver.findElement(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]")).getSize());
		WebElement elements=driver.findElement(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
		List<WebElement> checkboxele=driver.findElements(By.xpath("//input[@class=\"form-check-input\" and @type=\"checkbox\"]"));
//		for(int i=0;i<checkboxele.size();i++)
//		{
//			checkboxele.get(i).click();
//		}
//		
		//Using for each loop
//		for(WebElement checkbox:checkboxele)
//		{
//			checkbox.click();
//		}
		//select unselect checbox
		
		Thread.sleep(5000);
//		for(WebElement checkbox:checkboxele)
//		{
//			if(checkbox.isSelected())
//			{
//				checkbox.click();
//			}else
//			{
//				checkbox.click();
//			}
//		}
		
		//select specific checkboxes
		for(int i=0;i<checkboxele.size();i++)
		{
			if(i==1||i==3||i==6)
			{
				checkboxele.get(i).click();
			}
		}
		driver.close();
	
	}

}
