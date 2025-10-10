package PageObjects;

import java.time.Duration;
import java.util.NoSuchElementException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

public class RegisterNewUser  extends BasePage {

	public RegisterNewUser(WebDriver driver) {
		super(driver);
		}

	//locators
	@FindBy(xpath="//a[contains(text(),'Register')]")
	private WebElement registerlink;
     @FindBy(id="customer.firstName")
	private WebElement firstname;
	@FindBy(xpath="//input[@name='customer.lastName']")
	private WebElement lastname;
	@FindBy(xpath="//input[@name='customer.address.street']")
    private WebElement address;
	@FindBy(xpath="//input[@name='customer.address.city']")
	private WebElement city;
	@FindBy(xpath="//input[@name='customer.address.state']")
	private WebElement state;
	@FindBy(xpath="//input[@name='customer.address.zipCode']")
	private WebElement zipcode;
	@FindBy(xpath="//input[@name='customer.phoneNumber']")
	private WebElement phonenumber;
	@FindBy(xpath="//input[@name='customer.ssn']")
	private WebElement ssn;
	@FindBy(xpath="//input[@name='customer.username']")
	private WebElement username;
	@FindBy(xpath="//input[@name='customer.password']")
	private WebElement password;
	@FindBy(xpath="//input[@name='repeatedPassword']")
	private WebElement confirmpassword;
	@FindBy(xpath="//input[@value='Register']")
	private WebElement registerbutton;
	@FindBy(xpath="//h1[@class='title' and contains(text(),'Welcome')]")
	private WebElement welcomemessage;
	@FindBy(xpath="//p[text()='Your account was created successfully. You are now logged in.']")
	private WebElement successmessage;
	
	//methods
	
	public void clickRegisterLink() {
	    Wait<WebDriver> wait = new FluentWait<>(driver)
	            .withTimeout(Duration.ofSeconds(20))
	            .pollingEvery(Duration.ofSeconds(2))
	            .ignoring(NoSuchElementException.class);

	    WebElement element = wait.until(ExpectedConditions.elementToBeClickable(registerlink));
	    element.click();
	}
	public void enterFirstName(String fname) {
		
		firstname.clear();
		firstname.sendKeys(fname);
	}

	public void enterLastName(String lname) {
		
		lastname.clear();
		lastname.sendKeys(lname);
	}

	public void enterAddress(String addr) {
		address.clear();
		address.sendKeys(addr);
	}

	public void enterCity(String cty) {
		city.clear();
		city.sendKeys(cty);
	}

	public void enterState(String st) {
		state.clear();
		state.sendKeys(st);
	}
	
	public void enterZipCode(String zip) {
		zipcode.clear();
        zipcode.sendKeys(zip);
         	}
	
	
public void enterPhoneNumber(String phone) {
	phonenumber.clear();
	phonenumber.sendKeys(phone);
}

public void enterSSN(String ssnValue) {
	ssn.clear();
	ssn.sendKeys(ssnValue);
}

public void enterUsername(String user) {
	username.clear();
	username.sendKeys(user);
}

public void enterPassword(String pass) {
	password.clear();
	password.sendKeys(pass);
}

public void enterConfirmPassword(String confPass) {
	confirmpassword.clear();
	confirmpassword.sendKeys(confPass);
}

public void clickRegisterButton() {
	registerbutton.click();
}

public String getWelcomeMessage() {
	return welcomemessage.getText();
}

public String getSuccessMessage() {
	return successmessage.getText();
}
}

	


