package pageObjects;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MyAccountPage extends BasePage {

	
	public MyAccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath="//div[@class='message']//strong[1]")  // My Account page confirmation message after registration
	WebElement confirmationMessage;
	
	@FindBy(xpath="//h1[text()='My account']") // My account page Heading 
	WebElement msgHeading;
	
	@FindBy(xpath="//span[@class='ui-button-icon ui-icon ui-icon-closethick']")
	WebElement btnclose;
	
	@FindBy(xpath="//a[@class='show-mypage-links']")
	//@FindBy(xpath="")
	WebElement lnkUserAccount;
	////a[@class='show-mypage-links']
	
	@FindBy(xpath="//a[@class='logout']")
	WebElement lnklogout;
	
	public String getConfirmationMsg()
	{
		return confirmationMessage.getText();
	}
	
	public boolean isMyAccountPageExists()
	{
		try
		{
		return msgHeading.isDisplayed();
		}
		catch(Exception e)
		{
			return false; 
		}
	}
	
	public void clickUserAccount()
	{
		lnkUserAccount.click();
		
		/*Actions act=new Actions(driver);
		act.moveToElement(lnkUserAccount).click().perform();*/
		
		/*JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();",lnkUserAccount);*/
		
		/*WebDriverWait mywait=new WebDriverWait(driver,Duration.ofSeconds(10));
		mywait.until(ExpectedConditions.elementToBeClickable(lnkUserAccount));*/
		
	}
	
	public void clickLogout()
	{
		lnklogout.click();	
	}

	public void clickclosebutton() {
	
		btnclose.click();
		
	}
}
