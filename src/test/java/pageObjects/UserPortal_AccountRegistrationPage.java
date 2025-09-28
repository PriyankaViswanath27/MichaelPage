package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserPortal_AccountRegistrationPage extends BasePage{

	public UserPortal_AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='edit-field-first-name-0-value']")
	WebElement txtFirstName;
	
	@FindBy(xpath="//input[@id='edit-field-last-name-0-value']")
	WebElement txtLastName;
	
	@FindBy(xpath="//input[@id='edit-mail']")
	WebElement txtEmailAddress;
	
	@FindBy(xpath="//input[@id='edit-conf-mail']")
	WebElement txtConfirmEmailAddress;
	
	@FindBy(xpath="//input[@id='edit-pass']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='edit-submit']")
	WebElement btnSignUp;
	
	public void setUsername(String fname)
	{
		txtFirstName.sendKeys(fname);
	}
	
	public void setLastName(String lname)
	{
		txtLastName.sendKeys(lname);
	}
	
	public void setEmailAddress(String email)
	{
		txtEmailAddress.sendKeys(email);
	}
	
	public void setConfirmEmailAddress(String confirmemail)
	{
		txtConfirmEmailAddress.sendKeys(confirmemail);	
	}
	
	public void setPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	
	public void clickSignUp()
	{
		btnSignUp.click();
	}
	
	
	
}
