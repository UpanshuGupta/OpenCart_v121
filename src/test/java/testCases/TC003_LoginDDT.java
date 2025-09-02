package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObjects.HomePage;
import PageObjects.LoginPage;
import PageObjects.My_AccountPage;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass
{
    @Test(dataProvider = "LoginData", dataProviderClass = DataProviders.class,groups="Datadriven")
    public void verify_loginDDT(String email, String pwd, String expectedresult)
    {
        logger.info("*** Starting TC003_LoginDDT ****");

        try {
            HomePage hp = new HomePage(driver);
            hp.clickMyAccount();
            hp.clickLogin();

            LoginPage lp = new LoginPage(driver);
            lp.setEmail(email);
            lp.setPass(pwd);
            lp.ClickLoginbtn();

            // MyAccount Page
            My_AccountPage macc = new My_AccountPage(driver);
            boolean targetPage = macc.isMyAccountpageExist();

            /*
             Data is valid   => Login Success => test pass => logout
                                Login Failed  => test fail 
             Data is Invalid => Login fail    => test pass
                                Login Success => test fail => logout 
            */

            if(expectedresult.equalsIgnoreCase("Valid")) {
                if(targetPage) {
                    Assert.assertTrue(true);
                    macc.clickLogout();
                } else {
                    Assert.assertTrue(false);
                }
            } 
            else if(expectedresult.equalsIgnoreCase("Invalid")) {
                if(targetPage) {
                    Assert.assertTrue(false);
                    macc.clickLogout();
                } else {
                    Assert.assertTrue(true);
                }
            }

        } catch(Exception e) {
            Assert.fail();
        }

        logger.info("*** Finished TC003_LoginDDT ****");
    }
}
