package factory;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BaseClass 
{
	static WebDriver driver;
    static Properties p;
    static Logger logger;
    
    public static WebDriver initilizeBrowser() throws IOException
    {
    	p=getProperties();
    	String browser=p.getProperty("browser").toLowerCase();
    	
        //browser
    	switch (browser) 
	    {
	    	case "chrome"  : driver=new ChromeDriver(); break;
	    	case "edge" : driver = new EdgeDriver();break;
	    	case "firefox" : driver = new FirefoxDriver(); break;
	    	default : System.out.println("Invalid Browser"); return null;
	     }
   
    	 driver.manage().deleteAllCookies(); 
    	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    	 driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
    	 
    	 return driver;	 
    }
    
    public static WebDriver getDriver() 
    {
		return driver;
	}

    public static Properties getProperties() throws IOException
    {		 
    	FileInputStream file = new FileInputStream("./src/test/resources/config.properties");	
        p=new Properties();
    	p.load(file);
    	return p;
    }
    
    public static Logger getLogger() 
    {		 
    	logger=LogManager.getLogger(); //Log4j
    	return logger;
    }

    public static String randomeString()
    {
    	String generatedString=RandomStringUtils.randomAlphabetic(5);
    	return generatedString;
    }
    
    public static String randomeNumber()
    {
    	String generatedString=RandomStringUtils.randomNumeric(10);
    	return generatedString;
    }

    	
    public static String randomAlphaNumeric()
    {
    String str=RandomStringUtils.randomAlphabetic(5);
    String num=RandomStringUtils.randomNumeric(10);
    return str+num;
    }
}



