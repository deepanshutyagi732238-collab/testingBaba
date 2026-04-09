package pages;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class RadioButton extends baseLibrary {

    
    public RadioButton() {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//button[text()='×']")
    private WebElement close;

    @FindBy(xpath = "//a[@href='newdemo.html']")
    private WebElement practice;

    @FindBy(xpath = "//button[@data-target='#elements']")
    private WebElement element;

    @FindBy(xpath = "//*[@href='#tab_3']")
    private WebElement radioBtnTab;  
    
    @FindBy(xpath="//input[@id=\"yes\"]")
    private WebElement yesradio;

    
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

    public void clickRadioBtnTab() throws InterruptedException {
    	Thread.sleep(2000);
    	radioBtnTab.click();
    }
    
    public void clickonyes() throws InterruptedException {
    	Thread.sleep(2000);
    	yesradio.click();
    }
    
}
