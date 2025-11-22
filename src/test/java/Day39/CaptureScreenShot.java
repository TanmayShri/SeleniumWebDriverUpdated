package Day39;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CaptureScreenShot {
	public static void main(String args[]) 
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();
		
		//1) full page screenshot
		//TakesScreenshot ts=(TakesScreenshot)driver;
//		File sourcefile=ts.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File(System.getProperty("user.dir")+"\\screenshots\\fullpage.png");
//		sourcefile.renameTo(targetfile); // copy sourcefile to target file
//		driver.close();
		
		
//		WebElement featuredproduct=driver.findElement(By.xpath("//div[@class='product-grid home-page-product-grid']"));
//		File sourcefile=featuredproduct.getScreenshotAs(OutputType.FILE);
//		File targetfile=new File(System.getProperty("(user.dir)+\\screenshots\\featureproducts.png"));
//		sourcefile.renameTo(targetfile);
//		
		//Capture the screenshot of webElement
		
		WebElement logo=driver.findElement(By.xpath("//img[@alt=\"nopCommerce demo store\"]"));
		File sourcefile=logo.getScreenshotAs(OutputType.FILE);
		File targetfile=new File(System.getProperty("(user.dir)"+"\\screenshots\\logo.png"));
		sourcefile.renameTo(targetfile);
	}

}
