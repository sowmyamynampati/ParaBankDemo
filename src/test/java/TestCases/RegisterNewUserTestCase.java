package TestCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.RegisterNewUser;

public class RegisterNewUserTestCase extends BaseTestCase {
	RegisterNewUser registernewuser;

	@Test
	public void testOpenNewAccount() {
		 registernewuser= new RegisterNewUser(driver);
		 registernewuser.clickRegisterLink();
		 registernewuser.enterFirstName("Sowmya");
		 registernewuser.enterLastName("M");
		 registernewuser.enterAddress("123 Street");
		 registernewuser.enterCity("Chennai");
		 registernewuser.enterState("TN");
		 registernewuser.enterZipCode("600001");
		 registernewuser.enterPhoneNumber("9876543210");
		 registernewuser.enterSSN("123-45-6789");
		 registernewuser.enterUsername("sowmya@123");
		 registernewuser.enterPassword("Password@123");
		 registernewuser.enterConfirmPassword("Password@123");
		 registernewuser.clickRegisterButton();
		 registernewuser.getWelcomeMessage();
		 
		 String successMsg = registernewuser.getSuccessMessage();
		 System.out.println("Success Message: " + successMsg);
		 	// Add assertions to validate the messages
		 	Assert.assertEquals(registernewuser.getWelcomeMessage(), "Welcome sow");
		 	Assert.assertEquals(successMsg, "Your account was created successfully. You are now logged in.");
		    Assert.assertTrue(successMsg.contains("Your account was created successfully"));
		 	         	
		 	         	}
                      }  

