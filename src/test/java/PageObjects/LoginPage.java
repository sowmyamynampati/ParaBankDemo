package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	// locators
	@FindBy(name="username")
		private WebElement usernameField;
		@FindBy(name="password")
		private WebElement passwordField;
		@FindBy(xpath="//input[@value='Log In']")
		private WebElement loginButton;
		
		 //methods
		public void setUsernameField() {
			usernameField.sendKeys("sowmya@123");
		}
	public void setPasswordField() {
			passwordField.sendKeys("Password@123");
			}
	public void clickLoginButton() {
			loginButton.click();
			}
	
	}
