package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.LoginPage;
import PageObjects.OpenNewAccount;

   public class OpenNewAccountTestCase  extends BaseTestCase {
	// Test case implementation will go here
	@Test
	public void testOpenNewAccount() {
		//Create an instance of the LoginWithValidCrendentials page object
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setUsernameField();
		loginPage.setPasswordField();
	
		// Create an instance of the OpenNewAccount page object
		OpenNewAccount openAccountPage = new OpenNewAccount(driver);
		openAccountPage.selectAccountType("SAVINGS");
		openAccountPage.selectFromAccount("19560");
		openAccountPage.clickOpenNewAccount();
		
		// Add assertions to verify successful account creation
		String expectedMessage = "Congratulations, your account is now open.";
		String actualMessage = openAccountPage.getNewAccountMessage();
		Assert.assertTrue(actualMessage.contains(expectedMessage), "Account creation failed or confirmation message not found.");
	}
}
