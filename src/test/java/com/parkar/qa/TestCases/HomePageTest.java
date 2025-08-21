package com.parkar.qa.TestCases;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.parkar.qa.base.TestBase;
import com.parkar.qa.pages.HomePage;

public class HomePageTest extends TestBase{

	public HomePageTest() throws IOException {
		super();
		// TODO Auto-generated constructor stub
	}
	

	HomePage hp=new HomePage();
	
	@BeforeMethod
	public void setup() throws IOException {
		intialization();
		switchToNewWindow();
	

	}
	
	@Test(priority=1)
	public void pageTitle() throws InterruptedException
	{
		String Title=hp.verifyHomePageTitle();
		System.out.println("Title of Page::"+Title);
		Assert.assertEquals(Title, "Warby Parker: Eyewear Online | We've Got Your Eyes Covered");
		Thread.sleep(2000);
		
	}
	
	@Test(priority=2)
		public void  logoisDisplayed() throws InterruptedException
		{
			boolean logoD= hp.Parkarlogo();
			System.out.println("Logo of Zepto is Displayed::"+logoD);
			Assert.assertTrue(logoD);
			Thread.sleep(2000);
		
		}
	
	@Test(priority=3)
	public void productsearch() throws  IOException, InterruptedException
	{
		HomePage hp=new HomePage();
		Thread.sleep(3000);
		hp.closemanagewindow();
        Thread.sleep(500);
        hp.Clickonglasses();
        hp.Clickonmen();
        hp.Clicktobestsellerbutton();
        hp.Clickonshapebutton();
        Thread.sleep(700);
        hp.Clickonround();
        hp.Clickoncolorbutton();
        hp.ClickonCrystalcolor();
        Thread.sleep(900);
        hp.Clickonselectglass();
       
	}
	
	@AfterMethod
		void tearDown() throws InterruptedException
		{
			//Thread.sleep(10);
			driver.quit();
			
		}
	
}
