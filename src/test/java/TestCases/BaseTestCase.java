package TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

public class BaseTestCase {
	protected WebDriver driver;
	@Parameters({"browser"})
   @BeforeMethod
	public void setup(String browser, String os) {
		if(browser.equalsIgnoreCase("chrome")) 
		{
		 driver= new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			driver= new FirefoxDriver();
        }
        else if(browser.equalsIgnoreCase("edge")) {
             driver= new EdgeDriver();
        }
        else {
            try {
                throw new Exception("Browser not found");
            } catch (Exception e) {
                e.printStackTrace();
			}
		}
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

