package Day29;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ClosingSpecificBrowser {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.navigate().to("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//*[@id=\"app\"]/div[1]/div/div[1]/div/div[2]/div[3]/div[2]/p[2]/a")).click();
		
		Set<String> winid=driver.getWindowHandles();
		
		for(String winids:winid)
		{
			String title=driver.switchTo().window(winids).getTitle();
			if(title.equals("OrangeHRM")||(title.equals("Other Title")))
			{
				System.out.println(driver.getTitle());
			}
		}
		
	}

}
