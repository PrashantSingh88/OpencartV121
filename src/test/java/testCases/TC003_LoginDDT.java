package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.BaseClass;
import utilities.DataProviders;



public class TC003_LoginDDT extends BaseClass {

	@Test(dataProvider="LoginData" ,  dataProviderClass=DataProviders.class,groups="Datadriven") //Getting Data Provider from different package
	public void verify_loginDDT(String email,String pwd, String exp)
	{
		logger.info("*****  Starting TC_003_LoginDDT  *****");
		
		try {
		//HomePage
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//Login
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin();
		
//		LoginPage lp = new LoginPage(driver);
//		lp.setEmail(p.getProperty("email"));
//		lp.setPassword(p.getProperty("pwd"));
//		lp.clickLogin();
		
		//MyAccount
		MyAccountPage macc = new MyAccountPage(driver);
		boolean targetPage = macc.isMyAccountPageExists();
		
		/*Data is valid -- login Success - test Pass - logout
		  Data is valid -- login Failed - test Fail
		  
		  Data is Invalid - login Success - test fail - logout
		  Data is invalid -- login failed - test pass
		  */
		
		if(exp.equalsIgnoreCase("Valid"))
		{
			if(targetPage==true) 
			{
				macc.clickLogout();
				Assert.assertTrue(true);
			}
			else
			{
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid"))
		{
			if(targetPage == true)
			{
				macc.clickLogout();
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
			Assert.fail();
		}
		logger.info("*****  Finished TC_003_LoginDDT  *****");
	}
}
