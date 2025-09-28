package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage{

	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//a[@class='user_login']")
	WebElement Register_SignIn;
	
	//@FindBy(xpath="//button[@class='onetrust-close-btn-handler banner-close-button ot-close-link']")
	@FindBy(xpath="//button[normalize-space()='Continue without Accepting']")
	WebElement ContinueWithoutCookieLink;
	
	public void clickRegister_SignIn()
	{
		Register_SignIn.click();
	}
	
	public void clickContinueWithoutCookieLink()
	{
		ContinueWithoutCookieLink.click();
	}
	
}
