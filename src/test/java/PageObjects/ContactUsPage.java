package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ContactUsPage extends BasePage {
	
	public ContactUsPage(WebDriver driver) {
		super(driver);
	}
	//locators
	@FindBy(xpath="//a[text()='Contact Us']")
	private WebElement contactus;
	@FindBy(id="name")
	public WebElement name;
	@FindBy(id="email")
	private WebElement email;
	@FindBy(id="phone")
	private WebElement phone;
	@FindBy(id="message")
	private WebElement message;
	@FindBy(xpath="//input[@value='Submit']")
	private WebElement submit;
	
	//methods
	public void setcontactuslink() {
		contactus.click();
		}
	public void setname(String value) {
		name.sendKeys(value);
		}
	public void setemail(String value) {
		email.sendKeys(value);
        }
	public void setphone(String value) {
		phone.sendKeys(value);
	}

	public void setmessage(String value) {
        message.sendKeys(value);
	}

	public void clickSubmitButton() {
		submit.click();
	}
}
