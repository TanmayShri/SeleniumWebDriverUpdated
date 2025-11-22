package Day26;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
public class ConditionalMethods {
	public static void main(String args[])
	{
		WebDriver driver=new ChromeDriver();
		driver.get("http://demo.nopcommerce.com/register?returnUrl=%2F");
		driver.manage().window().maximize();
		WebElement logo=driver.findElement(By.xpath("/html/body/div[6]/div[1]/div[2]/div[1]/a/img"));
	    System.out.println("Disp[lay status of logo: " +logo.isDisplayed());
	    
	    WebElement firstname=driver.findElement(By.id("FirstName"));
	    System.out.println(firstname.isEnabled());
	    WebElement male_rd=driver.findElement(By.id("gender-male"));
	    WebElement female_rd=driver.findElement(By.id("gender-female"));
	    System.out.println(male_rd.isSelected());
	    System.out.println(female_rd.isSelected());
	    
	    
	    System.out.println("After selecting male");
	    driver.findElement(By.id("gender-male")).click();
	    System.out.println(male_rd.isSelected());
	    System.out.println(female_rd.isSelected());
	    

	    System.out.println("After selecting female");
	    driver.findElement(By.id("gender-female")).click();
	    System.out.println(male_rd.isSelected());
	    System.out.println(female_rd.isSelected());
	    
	    
	    driver.close();
	}

}
