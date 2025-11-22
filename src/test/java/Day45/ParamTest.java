package Day45;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class ParamTest {
	WebDriver driver;
	@BeforeClass
	@Parameters({"browser","url"})
	void setup(String br,String url)
	{
		
	}
	

}
