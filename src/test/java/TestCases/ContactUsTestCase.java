package TestCases;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.ContactUsPage;
import PageObjects.LoginPage;

public class ContactUsTestCase extends BaseTestCase {
	
	@Test
	public void testContactUsForm() throws InterruptedException {
		//login page
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setUsernameField();
		loginPage.setPasswordField();
		loginPage.clickLoginButton();
		//contact us page
	    ContactUsPage ContactUsPage = new ContactUsPage(driver);
		ContactUsPage.setcontactuslink();
		//parent window
		String WindowID =driver.getWindowHandle();
		Thread.sleep(2000);
		//child window
		Set<String>allwindows=driver.getWindowHandles();
		for (String handle : allwindows) {
			if (!handle.equals(WindowID)) {
				driver.switchTo().window(handle);
				String actualTitle=driver.getTitle();
				String expectedTitle="ParaBank | Contact Us";
				Assert.assertEquals(actualTitle, expectedTitle);
			    //fill the form
				WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
				wait.until(expectedCondition -> ContactUsPage.name.isDisplayed());
			    ContactUsPage.setname("Sowmya Reddy");
				ContactUsPage.setemail("sowmyareddymaaale@gmail.com");
				ContactUsPage.setphone("1234567890");
				ContactUsPage.setmessage("Hello, this is a test message.");
				ContactUsPage.clickSubmitButton();
				Thread.sleep(2000);
				String actualMessage=driver.switchTo().alert().getText();
				String expectedMessage="Thank you for your message. It has been sent.";
				Assert.assertEquals(actualMessage, expectedMessage);
				driver.switchTo().alert().accept();
				driver.close();
				driver.switchTo().window(WindowID);
				}
		}
		}
	}
