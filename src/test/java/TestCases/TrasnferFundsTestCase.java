package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjects.LoginPage;
import PageObjects.TransferFunds;

public class TrasnferFundsTestCase  extends BaseTestCase{
	

	@Test
	public void testTransferFunds() {
		//Login to the application with valid username and password
		LoginPage loginPage = new LoginPage(driver);
		loginPage.setUsernameField();
		loginPage.setPasswordField();
		loginPage.clickLoginButton();

		
		// Navigate to Transfer Funds page
		TransferFunds transferFundsPage = new TransferFunds(driver);
		transferFundsPage. clickTransferFundsLink();
		transferFundsPage.enterAmount("1000");
		transferFundsPage.selectFromAccount("230460");
		transferFundsPage.selectToAccount("230460");
		transferFundsPage.clickTransferButton();
		
		String pageTitle = transferFundsPage.getPageTitle();
		System.out.println("Page Title after transfer: " + pageTitle);
		// Add assertions as needed to verify the transfer was successful
		// For example, check for a success message or updated account balances
		Assert.assertEquals(pageTitle, "ParaBank | Transfer Complete!");
		}
}
