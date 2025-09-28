package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.MyAccountPage;
import pageObjects.User_LoginPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_MP_LoginTDD extends BaseClass {

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class,groups="DataDriven")
	public void verify_LoginDDT(String email, String pwd, String exp)
	{
         logger.info("*****  Starting TC003_MP_LoginTDD  *****");
		
		try 
		{
			//HomePage
			HomePage hp=new HomePage(driver);
			hp.clickContinueWithoutCookieLink();
	        hp.clickRegister_SignIn();
	        logger.info("Clicked on SignUp/Register link..");
			
	        //Login Page
			User_LoginPage lp = new User_LoginPage(driver);
			lp.setEmailAddress(email);
			lp.setPassword(pwd);
			lp.clickSignInbtn();
			logger.info("..Clicked on SignIn link");
			
			//MyAccount Page
			MyAccountPage map=new MyAccountPage(driver);
			logger.info("***clicking close button of pop up window on My Account page****");
			map.clickclosebutton();
			logger.info("** login successful and currently on my account page now ***");
			
			boolean targetPage=map.isMyAccountPageExists(); //if succesfully logged in then true
			
			logger.info("....User is on my account page and My account page exists function executed.....");
			//Assert.assertEquals(targetpage, true, "Login failed");
			//Assert.assertTrue(true);
			
			/*
			 * Data is valid -- login successful -- test passed -- logout
			 *               -- login failed ---- test failed 
			 *               
			 * Data is invalid --- login successful -- test fail -- logout
			 *                 --login failed --  test pass 
			 */
			
			if(exp.equalsIgnoreCase("valid")) // data is valid
			{
				if(targetPage==true) //login successful
				{
				map.clickUserAccount();
				map.clickLogout();
				Assert.assertTrue(true);//test passed
				}
				else //login failed
				{
					Assert.assertTrue(false);// test failed
				}
			}
			if(exp.equalsIgnoreCase("Invalid")) // invalid data
			{
				if(targetPage==true) // login is successful for invalid data
				{
					map.clickUserAccount();
					map.clickLogout();
					Assert.assertTrue(false);// make test fail
				}
				else
				{
					Assert.assertTrue(true);
				}
			}
			
		}
		catch(Exception e)
		{
			Assert.fail();
		}
		
		logger.info("**** Finished TC003_LoginTDD *****");
	}
	
}
