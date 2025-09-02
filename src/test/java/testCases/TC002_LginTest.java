package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.My_AccountPage;
import testBase.BaseClass;

public class TC002_LginTest extends BaseClass
{
	@Test(groups={"sanity","master"})
	public void verify_Login()
	{
		logger.info("**** Starting TC002_LginTest ***** ");
		
		try {
	
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		
		LoginPage lp = new LoginPage(driver);
		lp.setEmail(p.getProperty("email"));
		lp.setPass(p.getProperty("password"));
		lp.ClickLoginbtn();
		
		//MyAccount-Page
		My_AccountPage macc = new My_AccountPage(driver);
		boolean targetPage=macc.isMyAccountpageExist();
		
		Assert.assertEquals(targetPage, true,"Login Failed");
		}catch(Exception e)
		{
			Assert.fail();
		}
		logger.info("**** TC002_LginTest Failed ***** ");
	}
	
}
