package Day39;

import java.io.File;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EnableExtentionAtRunTime {
	public static void main(String args[])
	{
		ChromeOptions op=new ChromeOptions();
		File file=new File("D:\\CRX extention\\SelectorsHub-Chrome-Web-Store.crx");
		op.addExtensions(file);
		WebDriver driver=new ChromeDriver();
		driver.get("https://demo.nopcommerce.com/");
	}

}
