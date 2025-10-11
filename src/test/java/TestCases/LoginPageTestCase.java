package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.LoginPage;

public class LoginPageTestCase extends BaseTestCase {
	
	@Test(priority = 1)
	public void testValidLogin() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setUsernameField();
		loginPage.setPasswordField();
		loginPage.clickLoginButton();

		// Add assertions to verify successful login
		String expectedTitle = "ParaBank | Accounts Overview";
		String actualTitle = driver.getTitle();
		Assert.assertEquals(actualTitle, expectedTitle, "Login failed or unexpected page title.");
	}

@Test
  public void testInvalidLogin() {
     
	LoginPage loginPage = new LoginPage(driver);
	loginPage.setUsernameField();
	loginPage.setPasswordField();
	loginPage.clickLoginButton();

	// Add assertions to verify successful login
	String expectedTitle = "ParaBank | Error";
	String actualTitle = driver.getTitle();
	Assert.assertEquals(actualTitle.contains(expectedTitle), true, "Login failed or unexpected page title");
}
}


