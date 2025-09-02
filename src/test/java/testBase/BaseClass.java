package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.Logger;

public class BaseClass 
{
public static WebDriver driver;
protected Logger logger;
public Properties p;

	@Parameters({"os","browser"})
	@BeforeClass(groups={"sanity","Regression","master"})
	public void setup(String os , String br) throws IOException
	{
		//Loading Config.Properties file
		FileReader file = new FileReader(".//src//test//resources//config.properties");
		p = new Properties();
		p.load(file);
		
		
		//Logger
		logger = LogManager.getLogger(this.getClass());
		
		
		// for Remote_execution
		if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		{
			
			DesiredCapabilities capabilities = new DesiredCapabilities();
			
			// OS
			
			if(os.equalsIgnoreCase("windows"))
			{
				capabilities.setPlatform(Platform.WIN10);
			}
			else if(os.equalsIgnoreCase("mac"))
			{
				capabilities.setPlatform(Platform.MAC);
			}
			else if(os.equalsIgnoreCase("linux"))
			{
				capabilities.setPlatform(Platform.LINUX);
			}
			else {
				System.out.println("No Matching OS");
				return;
			}
			
			// BROwser
			switch(br.toLowerCase())
			{
			case"chrome": capabilities.setBrowserName("chrome");break;
			case"edge": capabilities.setBrowserName("MicrosoftEdge");break;
			case"firefox": capabilities.setBrowserName("firefox");break;
			default:System.out.println("No matching os");
			return;
			}
			
			driver = new RemoteWebDriver(new URL("http://172.24.144.1:4444/wd/hub"),capabilities);
		}
		
		
		// For=>Local Execution
		
		if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		{
			
			
			switch(br.toLowerCase())
			{
			case"chrome":driver=new ChromeDriver();break;
			case"edge":driver = new EdgeDriver();break;
			case"firefox":driver = new FirefoxDriver();break;
			default: System.out.println("Invalid Browser");
			return;
			}	
		}
		
		
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();
	}
	
	
	@AfterClass(groups={"sanity","Regression","master"})
	public void tearDown()
	{
		driver.close();
	}
	
	
	public String randomString()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		return generatedString;
	}
	
	public String randomNum()
	{
		String generatedNum = RandomStringUtils.randomNumeric(10);
		return generatedNum;
	}
	
	public String Alphanumeric()
	{
		String generatedString=RandomStringUtils.randomAlphabetic(5);
		String generatedNum = RandomStringUtils.randomNumeric(10);
		return(generatedString+"@"+generatedNum);
		
	}
	
	public static String captureScreen(String tname)
	{
		String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		
		TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		
		String targetFilepath = System.getProperty("user.dir")+"\\Screenshots\\"+ tname + "_" + timeStamp + ".png";
		File targetFile = new File(targetFilepath);
		
		sourceFile.renameTo(targetFile);
		return targetFilepath;
			
	}
}
