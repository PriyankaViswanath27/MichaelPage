package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.UserPortal_AccountRegistrationPage;
import pageObjects.User_LoginPage;
import testBase.BaseClass;

public class TC001_MP_AccountRegistration extends BaseClass {

	@Test(groups= {"Regression","Master"})
	public void verifyAccountRegistration()
	{
		
		logger.info("***** Starting TC001_MP_AccountRegistrationTest *****");
		
		try
		{
		HomePage hp=new HomePage(driver);
		hp.clickContinueWithoutCookieLink();
		hp.clickRegister_SignIn();
		logger.info("** Clicked on Register/SignIn link on HomePage**");
		
		User_LoginPage lp=new User_LoginPage(driver);
		lp.clickCreateAccount();
		logger.info("**  Clicked on Sign Up link on Login Page **");
		
		UserPortal_AccountRegistrationPage regPage=new UserPortal_AccountRegistrationPage(driver);
		logger.info(" Providing user details on registration page ...");
		regPage.setUsername(randomString().toUpperCase());
		regPage.setLastName(randomString().toUpperCase());
		String emailaddress=randomString()+"@gail.com";
		regPage.setEmailAddress(emailaddress);
		regPage.setConfirmEmailAddress(emailaddress);
		regPage.setPassword(randomAlphaNumeric()+"abc123");
		regPage.clickSignUp();
		
		MyAccountPage accountPage=new MyAccountPage(driver);
		
		logger.info("...validating expected message on MyAccountPage after registration/sign up... ");
		
		String confirm_message=accountPage.getConfirmationMsg();
		
		if(confirm_message.equals("Your account has been created and you are now logged in"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("Test Failed....");
			logger.debug("Debug logs..."); // this will execute only if log level = debug is specified in log4j.xml
			Assert.assertTrue(false);
			
		}
		//Assert.assertEquals(confirm_message, "Your account has been created and you are now logged in");
		}
		catch(Exception e)
		{
			Assert.fail();
			
		}

	}
	
	
}
