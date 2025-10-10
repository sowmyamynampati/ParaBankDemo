package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class TransferFunds extends BasePage {

	public TransferFunds(WebDriver driver) {
		super(driver);
	}
	// locators
	@FindBy(xpath="//a[text()='Transfer Funds']")
	private WebElement transferFundsLink;
	@FindBy(xpath="//input[@id='amount']")
	private WebElement amountInput;
	@FindBy(id="fromAccountId")
	private WebElement fromAccount;
	@FindBy(id="toAccountId")
	private WebElement toAccount;
	@FindBy(xpath="//input[@type='submit']")
	private WebElement transferButton;
	
    // methods
	public void clickTransferFundsLink() {
		transferFundsLink.click();
	}

	public void enterAmount(String amount) {
		amountInput.sendKeys(amount);
	}

	public void selectFromAccount(String account) {
		Select fromAcc = new Select(fromAccount);
		fromAcc.selectByVisibleText(account);
	}
	
	public void selectToAccount(String account) {
		Select toAcc = new Select(toAccount);
		toAcc.selectByVisibleText(account);
	}
	public String getPageTitle() {
		return driver.getTitle();
	}
	

	public void clickTransferButton() {
		transferButton.click();
	}
	
}
