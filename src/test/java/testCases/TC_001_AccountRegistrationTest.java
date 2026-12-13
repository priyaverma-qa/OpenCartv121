package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.BaseClass;

public class TC_001_AccountRegistrationTest extends BaseClass
{
	
	@Test(groups= {"Regression","Master"})
	public void verify_account_registration()
	{
		logger.info("****Staring TC_001_AccountRegistrationTest****");
		
		try 
		{
			HomePage hp=new HomePage(driver);
			
			/*
			hp.clickMyaccount();
			logger.info("Clicked on MyAccount Link");
			
			hp.clickRegister();
			logger.info("Clicked on Register Link");
			*/
			
			hp.clickRegister();
			logger.info("Clicked on MyAccount and Register Links");
			
			AccountRegistrationPage regpage=new AccountRegistrationPage(driver);
			
			logger.info("Providing customer details...");
			regpage.setFirstName(randomeString().toUpperCase());
			regpage.setLastName(randomeString().toUpperCase());
			regpage.setEmail(randomeString()+"@gmail.com");
			regpage.setTelephone(randomeNumber());
			
			String password=randomAlphaNumeric();  // to get the same password
			
			regpage.setPassword(password);
			regpage.setConfirmPassword(password);
			
			regpage.setPrivacyPolicy();
			regpage.clickContinue();
			
			
			logger.info("Validating expected message...");
			String confmsg=regpage.getConfirmationMsg();
			
			if(confmsg.equals("Your Account Has Been Created!"))
			{
				Assert.assertTrue(true);
			}
			else
			{
				logger.error("Test failed...");
				logger.debug("Debug Logs...");
				Assert.assertTrue(false);
			}
			//Assert.assertEquals(confmsg, "Your Account Has Been Created!!!");
		}
		
		catch(Exception e)
		{
			Assert.fail("Test failed due to exception: " + e.getMessage());
		}
		
		logger.info("****Finished TC_001_AccountRegistrationTest****");
		
	 }	
	
}