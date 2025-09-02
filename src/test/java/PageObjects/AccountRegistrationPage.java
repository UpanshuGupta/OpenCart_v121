package PageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage 
{
	
	WebDriver driver;
	
    public  AccountRegistrationPage(WebDriver driver)
    {
    	super(driver);
    }
    
    @FindBy(xpath="//input[@id='input-firstname']")
    WebElement txtFirstName;
    
    @FindBy(xpath="//input[@id='input-lastname']")
    WebElement txtLastName;
    
    @FindBy(xpath="//input[@id='input-email']")
    WebElement txtEmail;
    
    @FindBy(xpath="//input[@id='input-telephone']")
    WebElement txtTelephone;
    
    @FindBy(xpath="//input[@id='input-password']")
    WebElement txtPassword;
    
    @FindBy(xpath="//input[@id='input-confirm']")
    WebElement txtConfirmPass;
    
    @FindBy(xpath="//input[@name='agree']")
    WebElement chkdPolicy;
    
    @FindBy(xpath="//input[@value='Continue']")
    WebElement btnContinue;
    
    @FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
    WebElement MsgConfirmation;
    
    
    
    //========================================================================================
    
    public void setFirstName(String fname)
    {
    	 txtFirstName.sendKeys(fname);
    }
    
    public void setLastName(String lname)
    {
    	txtLastName.sendKeys(lname);
    }
    
    public void setEmail(String email)
    {
    	txtEmail.sendKeys(email);
    }
    
    public void setTelephone(String tel)
    {
    	txtTelephone.sendKeys(tel);
    }
    
    public void setPassword(String pwd)
    {
    	txtPassword.sendKeys(pwd);
    }
    
    public void setConfirmPassword(String pwd)
    {
    	txtConfirmPass.sendKeys(pwd);
    }
    
    public void setPrivacypolicy()
    {
    	chkdPolicy.click();
    }
    
    public void ClickContinue()
    {
    	btnContinue.click();
    }
    
    public String getConfirmMessage()
    {
    	try {
    		return(MsgConfirmation.getText());
    	}catch(Exception e)
    	{
    		return(e.getMessage());
    	}
    }
}
