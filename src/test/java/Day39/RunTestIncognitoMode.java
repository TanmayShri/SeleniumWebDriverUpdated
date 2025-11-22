package Day39;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class RunTestIncognitoMode {
	public static void main(String args[])
	{
		ChromeOptions op=new ChromeOptions();
		op.addArguments("--incognito");
		WebDriver driver=new ChromeDriver(op);
		driver.get("https://demo.opencart.com/");
		System.out.println(driver.getCurrentUrl());
	}

}
