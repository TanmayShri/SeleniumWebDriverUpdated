package Day40;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BrokenLinks {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5000));
		driver.get("http://www.deadlinkcity.com/");
		driver.manage().window().maximize();
		
		List<WebElement> links=driver.findElements(By.tagName("a"));
		System.out.println(links.size());
		int noOfBrokenLinks=0;
		for(WebElement linkelement:links)
		{
			String hrefattValue=linkelement.getAttribute("href");
			if(hrefattValue==null || hrefattValue.isEmpty())
			{
				System.out.println("href attribute value is null or empty so not possible to check ");
				continue;
			}
			try
			{
				URL linkurl=new URL(hrefattValue);
				HttpURLConnection conn=(HttpURLConnection)linkurl.openConnection();
				conn.connect();
				if(conn.getResponseCode()>400)
				{
					System.out.println(hrefattValue+"broken link");
					noOfBrokenLinks++;
				}
				else
				{
					System.out.println(hrefattValue+"not broken linkl");
				}
			}
			catch(Exception e)
			{
				
			}
			System.out.println("Number of Broken Linkas"+noOfBrokenLinks);
		}
		
		
	}

}
