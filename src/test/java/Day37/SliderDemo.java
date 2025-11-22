package Day37;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;
public class SliderDemo {
	public static void main(String args[]) throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.jqueryscript.net/demo/Price-Range-Slider-jQuery-UI/");
		WebElement min_slider=driver.findElement(By.xpath("//div[@class=\"price-range-block\"]//span[1]"));
		System.out.println("Minimum slider location"+min_slider.getLocation());
		Actions act=new Actions(driver);
       //min slider
		act.dragAndDropBy(min_slider, 100, 249).perform();
		Thread.sleep(5000);
		System.out.println("min dlider location after movement"+min_slider.getLocation());
		
		//max slider
		WebElement max_slider=driver.findElement(By.xpath("//div[@class=\"price-range-block\"]//span[2]"));
		act.dragAndDropBy(max_slider, -75, 249).perform();
		System.out.println(max_slider.getLocation());
		
		driver.close();
	}

}
