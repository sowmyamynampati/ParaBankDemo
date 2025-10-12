package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTestCase {
	protected WebDriver driver;
	
   @BeforeMethod
	public void setup() {
	driver= new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://parabank.parasoft.com/parabank/index.htm");
	driver.manage().deleteAllCookies();
	driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
	}
	  @AfterMethod
	public void teardown() {
		  if (driver != null) {
		driver.quit();
		}
		}
}

