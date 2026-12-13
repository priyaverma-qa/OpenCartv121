package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;

public class TC_002_LoginTest extends BaseClass
{

	@Test(groups={"Sanity","Master"})
	public void verify_login()
	{
		logger.info("**** Starting TC_002_LoginTest ****");
		
		try
		{
			//HomePage
			HomePage hp=new HomePage(driver);
			
			hp.clickMyaccount();
			logger.info("Clicked on MyAccount Link");
			
			hp.clickLogin();
			logger.info("Clicked on Login Link");
			
			
			//LoginPage
			LoginPage lp=new LoginPage(driver);
			logger.info("Providing Login details...");
			
			lp.setEmail(p.getProperty("email"));
			lp.setPassword(p.getProperty("password"));
			lp.clickLogin();
			
			
			//MyAcoount
			MyAccountPage mp=new MyAccountPage(driver);
			boolean targetPage=mp.isMyAccountPageExists();
			
			//Assert.assertEquals(targetPage, true, "Login failed");
			Assert.assertTrue(targetPage);			
			
		}
		
		catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("**** Finished TC_002_LoginTest ****");
	}
}
