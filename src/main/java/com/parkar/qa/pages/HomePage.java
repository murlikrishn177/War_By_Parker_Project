package com.parkar.qa.pages;

import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.parkar.qa.base.TestBase;

public class HomePage extends TestBase{

	public HomePage() throws IOException {
		super();
		// TODO Auto-generated constructor stub
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath="(//*[@class='logo_tabletLogo__A9YS0'])[1]")
	WebElement logo;
	
	@FindBy(xpath = "//button[@aria-label='close banner']")
    WebElement cookies;

    @FindBy(xpath = "(//span[text()='Sunglasses'])[1]")
    WebElement clickonglasses;
    
    @FindBy(xpath = "(//span[text()='Shop Men'])[1]")
    WebElement clickonmen;
    
    @FindBy(xpath = "(//span[text()='Bestsellers'])[1]")
    WebElement clicktobestsellerbutton;
    
    @FindBy(xpath = "(//div[@class='c-kSfmNJ'])[2]")
    WebElement clickonshapebutton;
    
    @FindBy(xpath = "//div[@class='c-cmpvrW']//label[@for='checkbox-shapes-Round-desktop-tablet']")
    WebElement clickonround;
    
    @FindBy(xpath = "(//div[@id='accordion-Color'])[1]")
    WebElement clickoncolorbutton;
    
    @FindBy(xpath = "//span[text()='Crystal']")
    WebElement clickonCrystalcolor;
    
    @FindBy(xpath ="(//img[@alt='Cooper Seaweed Crystal with Riesling'])[1]")
    WebElement clickonselectglass;
    
    @FindBy(xpath = "//span[normalize-space()='Select lenses and buy']")
    WebElement clickonselectlensandbuy;

    @FindBy(xpath="//div[@class='c-fkkDLT c-fkkDLT-ibDGmTT-css']//span[@class='html-text_container__QlHCK']")
    WebElement Selectaprescriptiontype;
    
    @FindBy(xpath="(//span[normalize-space()='Continue with polarized grey'])[1]")
    WebElement  Selectalenscolor;
    
    @FindBy(xpath="(//span[normalize-space()='Clean My Lenses Kit'])[1]")
    WebElement CleanMyLensesKit;

    @FindBy(xpath = "(//span[normalize-space()='Add to cart'])[1]")
    WebElement addtocart;
    @FindBy(xpath="(//span[normalize-space()='Add to cart: $165'])[1]")
    WebElement addtocart1;
    @FindBy(xpath="(//span[normalize-space()='Next step'])[1]")
    WebElement nextstep;

    
    public String verifyHomePageTitle() {
		  return driver.getTitle();
		  
	  }
    
    public boolean Parkarlogo()
	 {
		 return logo.isDisplayed();
	 }
	

    public void closemanagewindow() {
    	cookies.click();
    }
   
    public void Clickonglasses() throws  InterruptedException {
    	clickonglasses.click();
        Thread.sleep(3000);
    }

    public void Clickonmen() throws InterruptedException {
    	clickonmen.click();
        Thread.sleep(4000);
    }

    
    public void Clicktobestsellerbutton() throws InterruptedException {
    	clicktobestsellerbutton.click();
        Thread.sleep(4000);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,500)", "");
    }

    public void Clickonshapebutton() throws InterruptedException {
    	clickonshapebutton.click();
        Thread.sleep(4000);
    }

    public void Clickonround() {
    	clickonround.click();
    }

    public void Clickoncolorbutton() {
    	clickoncolorbutton.click();
    }

    public void ClickonCrystalcolor() {
    	clickonCrystalcolor.click();
    }

    public void Clickonselectglass() throws InterruptedException {
        //driver.switchTo().frame("gtag-tracking-pixel");
        Thread.sleep(3000);
        clickonselectglass.click();
        Thread.sleep(3000);
        clickonselectlensandbuy.click();
        Thread.sleep(3000);
        Selectaprescriptiontype.click();  
        Thread.sleep(3000);
        Selectalenscolor.click();
        Thread.sleep(3000);
        CleanMyLensesKit.click();
        Thread.sleep(3000);
        addtocart.click();
        Thread.sleep(3000);
        addtocart1.click();
        Thread.sleep(3000);
        nextstep.click();
    }

   
}
