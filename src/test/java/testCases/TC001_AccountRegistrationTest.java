package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.AccountRegistrationPage;
import PageObjects.HomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest extends BaseClass
{
	
	@Test(groups={"Regression","master"})
	public void verify_account_registration()
	{
		
		logger.info("***** Starting TC001_AccountRegistrationTest ****");
		
		try 
		{
		HomePage hp = new HomePage(driver);
		hp.clickMyAccount();
		hp.clickRegister();
		logger.info("***** Clicking on Register-Link ****");
		
		AccountRegistrationPage regpage = new AccountRegistrationPage(driver);
		
		logger.info("***** Providing coustomer Details ****");
		regpage.setFirstName(randomString().toUpperCase());
		regpage.setLastName(randomString().toUpperCase());
		
		regpage.setEmail(randomString()+"@gmail.com");
		regpage.setTelephone(randomNum());
		
		String Pass = Alphanumeric();
		regpage.setPassword(Pass);
		regpage.setConfirmPassword(Pass);
		
		
		regpage.setPrivacypolicy();
		regpage.ClickContinue();
		
		logger.info("***** Validating Expected Message ****");
		String confmMsg = regpage.getConfirmMessage();
		Assert.assertEquals(confmMsg, "Your Account Has Been Created!");
		
		}catch(Exception E)
		{
			logger.error("Test Failed");
			logger.debug("Debug logs");
			Assert.fail();
		}
	}
	
	
}
