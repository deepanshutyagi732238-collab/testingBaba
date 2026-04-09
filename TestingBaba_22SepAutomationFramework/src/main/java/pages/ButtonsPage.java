package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class ButtonsPage extends baseLibrary{
	public  ButtonsPage() 
	
	{
		  PageFactory.initElements(driver, this);
	}
	
	 @FindBy(xpath = "//button[text()='×']")
	    private WebElement close;

	    @FindBy(xpath = "//a[@href='newdemo.html']")
	    private WebElement practice;

	    @FindBy(xpath = "//button[@data-target='#elements']")
	    private WebElement element;
	    
	    @FindBy(xpath="//a[@href=\"#tab_5\"]")
	    private WebElement buttonsbtn;
	    
	    @FindBy(xpath="//button[@ondblclick=\"doubletext()\"]")
	    private WebElement doubleckick;
	    
	    @FindBy(xpath="//button[@oncontextmenu=\"righttext()\"]")
	    private WebElement rightclick;
	     @FindBy(xpath="//button[@onclick=\"clicktext()\"]")
	     private WebElement normalclick;
	    
	    public void clickClose() throws InterruptedException {
	        Thread.sleep(2000);
	     	close.click();
	     }

	     public void clickPractice() throws InterruptedException {
	     	Thread.sleep(2000);
	     	practice.click();
	     }

	     public void clickElement() throws InterruptedException {
	     	Thread.sleep(2000);
	     	element.click();
	     }
	     
	     public void clickonbuttons() throws InterruptedException {
	    	 Thread.sleep(2000);
	    	 buttonsbtn.click();
	     }
	     public void doubleclick() {
	    	 
	    	 doubleclickelement(doubleckick);
	     }
	     
	     public void rightclick() {
	    	 Rightclickelement(rightclick);
	     }
	     public void normalclick() {
	    	 normalclickelement(normalclick);
	     }
	    
	    

}
