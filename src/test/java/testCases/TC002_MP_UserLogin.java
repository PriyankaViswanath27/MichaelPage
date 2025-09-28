package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.User_LoginPage;
import testBase.BaseClass;

public class TC002_MP_UserLogin extends BaseClass {
	
	@Test(groups={"Sanity","Master"})
		public void verifyUserLogin()
		{
		
		logger.info("*****  Starting TC002_MP_UserLogin test *****");
		
		try {
			HomePage hp=new HomePage(driver);
			hp.clickContinueWithoutCookieLink();
	        hp.clickRegister_SignIn();
	        logger.info("Clicked on SignUp/Register link..");
			
			User_LoginPage lp = new User_LoginPage(driver);
			logger.info("Entering login details on user login page.....");
			lp.setEmailAddress(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickSignInbtn();
			
			logger.info("..Clicked on SignIn link");
			
			MyAccountPage map=new MyAccountPage(driver);
			
			boolean targetpage=map.isMyAccountPageExists();
			Assert.assertEquals(targetpage, true, "Login failed"); //first 2 parameters check for if targetpage and expected  page is true , return true else returns message Login failed.
			//Assert.assertTrue(targetPage);
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("****** Finished TC002_MP_UserLogintest *******");
		}
	

}
