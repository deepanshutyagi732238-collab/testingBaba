package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class checkbox extends baseLibrary {
	
	 {
        PageFactory.initElements(driver, this);
        }
	
    @FindBy(xpath="//button[text()='×']")
	private WebElement close;
    
    @FindBy(xpath="//a[@href='newdemo.html']")
    private WebElement practice;
    
    @FindBy(xpath="//button[@data-target='#elements']")
    private WebElement element;
    
    @FindBy(xpath="//*[@href=\"#tab_2\"]")
    private WebElement checkbox;
    
    @FindBy(xpath="//input[@id='myCheck']")
    private WebElement mobilecheck;
    
    @FindBy(xpath = "//*[@id=\"mylaptop\"]")
    private WebElement laptopcheck;
    
    @FindBy(xpath = "//*[@id=\"mydesktop\"]")
    private WebElement desktopcheck;
    
    @FindBy(xpath="//*[@src=\"Checkbox.html\"]")
    private WebElement iframe;
    
    public void clickonclose() throws InterruptedException 
    {   
		Thread.sleep(2000);

    	close.click();
    }
    
	public void clickonpractice()
	{
		practice.click();
	}
	
	public void clickonelement()
	{
		element.click();
	}
	
	public void clickoncheckbox() throws InterruptedException
	{
		Thread.sleep(2000);
		checkbox.click();
	}
	
	public void clickonmobilecheck() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.switchTo().frame(iframe);
		mobilecheck.click();
	}
	public void clickonlaptop()
	{
		laptopcheck.click();
	}
	
	public void clickondesktop()
	{
		desktopcheck.click();
		driver.switchTo().defaultContent();
	}
}


