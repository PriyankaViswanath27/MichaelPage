package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class User_LoginPage extends BasePage{

	public User_LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[normalize-space()='Create an account']")
	WebElement linkRegistration;
	
	@FindBy(xpath="//input[@id='edit-name']")
	WebElement txtEmailAddress;
	
	@FindBy(xpath="//input[@id='edit-pass']")
	WebElement txtPassword;
	
	@FindBy(xpath="//input[@id='edit-submit']")
	WebElement btnSignIn;
	
	public void clickCreateAccount()
	{
		linkRegistration.click();
	}
	
	public void setEmailAddress(String email)
	{
		txtEmailAddress.sendKeys(email);
	}
	
	public void setPassword(String password)
	{
		txtPassword.sendKeys(password);
	}
	
	public void clickSignInbtn()
	{
		btnSignIn.click();
	}
	
}
