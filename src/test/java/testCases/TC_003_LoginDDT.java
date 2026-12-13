package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC_003_LoginDDT extends BaseClass
{

	@Test(dataProvider="LoginData", dataProviderClass=DataProviders.class, groups="Datadriven")  //getting from different package
	public void verifyLoginDDT(String email, String pwd, String exp) throws InterruptedException
	{
		logger.info("**** Starting TC_003_LoginDDT ****");

			try
			{
				//HomePage
				HomePage hp=new HomePage(driver);		
				hp.clickMyaccount();
				hp.clickLogin();
				
				
				//LoginPage
				LoginPage lp=new LoginPage(driver);				
				lp.setEmail(email);
				lp.setPassword(pwd);
				lp.clickLogin();
				
				
				//MyAcoount
				MyAccountPage mp=new MyAccountPage(driver);
				boolean targetPage=mp.isMyAccountPageExists();
				
				
				if(exp.equalsIgnoreCase("Valid"))
				{
					if(targetPage==true)
					{
						Assert.assertTrue(true);
						mp.clickLogout();
					}
					else
					{
						Assert.assertTrue(false);
					}
				}
				if(exp.equalsIgnoreCase("Invalid"))
				{
					if(targetPage==true)
					{
						mp.clickLogout();
						Assert.assertTrue(false);				
					}
					else
					{
						Assert.assertTrue(true);
					}
				}
			}

			catch(Exception e)
			{
				Assert.fail("An exception occurred: " + e.getMessage());
			}
			
			Thread.sleep(3000);
			logger.info("**** Finished TC_003_LoginDDT *****");

	}
}
