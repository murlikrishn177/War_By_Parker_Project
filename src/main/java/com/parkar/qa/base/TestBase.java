package com.parkar.qa.base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class TestBase {
	
	//protected static String parentWindowHandler;
		public static WebDriver driver;
	    public static Properties prop;
		public TestBase() throws IOException 
		{
			
			prop= new Properties();
		    FileInputStream ip= new FileInputStream("C:\\Users\\ADMIN\\Selenium\\War_By_Parker_Project\\src\\main\\java\\com\\parkar\\qa\\config\\config.properties");
		    prop.load(ip);
			
		}
		
		
		public static void intialization() {
			
		   String browserName=prop.getProperty("browser");
		   
		   if(browserName.equals("chrome"))
			   
		   {   
			 
			   driver = new ChromeDriver();
			   
			   
		   }
			
		   else if(browserName.equals("edge"))
		   {
			   driver= new EdgeDriver();
		   }
		   driver.manage().window().maximize();
		   driver.manage().deleteAllCookies();
		   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  // driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		   
		   driver.get(prop.getProperty("url"));


		}
		
		 public void switchToNewWindow()
		    {
		        String originalWindow = driver.getWindowHandle();
		        for (String windowHandle : driver.getWindowHandles()) 
		        {
		            if (!windowHandle.equals(originalWindow)) 
		            {
		                driver.switchTo().window(windowHandle);
		                break;
		            }
		        }
		    }

		 
		 public String captureScreen(String tname)
			{
				String timeStamp= new SimpleDateFormat("yyyyMMddHHmmss").format(new Date(0, 0, 0));
				
				File srcfile= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
				String targetfilepath=System.getProperty("user.dir")+"\\Screenshots\\"+ tname + " _"+ timeStamp + ".png";
				File targetfile= new File(targetfilepath);
				
				srcfile.renameTo(targetfile);
				return targetfilepath;
			}
}
