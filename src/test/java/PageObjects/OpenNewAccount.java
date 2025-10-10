package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenNewAccount extends BasePage {
	// Constructor
	public OpenNewAccount(WebDriver driver) {
		super(driver);
	}

	// Locators
	@FindBy(xpath= "//select[@id='type']")
	private WebElement accountTypeDropdown;
	@FindBy(xpath = "//select[@id='fromAccountId']")
	private WebElement fromAccountDropdown;
	@FindBy(xpath = "//input[@value='Open New Account']")
	private WebElement openNewAccountButton;
	@FindBy(css = "#newAccountId + p")
	private WebElement newAccountMessage;
	
	//
	// Methods
	public void selectAccountType(String accountType) {
		accountTypeDropdown.sendKeys(accountType);
	}
	
	public void selectFromAccount(String accountId) {
		fromAccountDropdown.sendKeys(accountId);
	}
	
	public void clickOpenNewAccount() {
		openNewAccountButton.click();
	}

	public String getNewAccountMessage() {
		return newAccountMessage.getText();
	}	
	
}