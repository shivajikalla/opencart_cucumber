package stepDefinitions;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;

import factory.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks
{
	
	static WebDriver driver;
	Properties p;
    
   @Before
   public void setup() throws IOException
   {
   	 driver=BaseClass.initilizeBrowser();
   	    	
   	 p=BaseClass.getProperties();
   	 driver.get(p.getProperty("url"));
   	 driver.manage().window().maximize();		
   }
		  
   @After
   public void tearDown() 
   {
      driver.quit();     
   }
   
//   @AfterStep
//   public void addScreenshot(Scenario scenario) 
//   { 
//   	   // this is for cucumber junit report
//       if(scenario.isFailed()) 
//       {
//       	 TakesScreenshot ts=(TakesScreenshot) driver;
//       	 byte[] screenshot=ts.getScreenshotAs(OutputType.BYTES);
//       	 scenario.attach(screenshot, "image/png",scenario.getName());       	            
//       }    
//   }


}
