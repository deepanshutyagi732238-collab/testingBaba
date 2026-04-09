package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import baseLibrary.baseLibrary;
import pages.RadioButton;


public class RadioButtonTest extends baseLibrary {
	
RadioButton ob;

    @BeforeTest
    public void setupbrowser() {
        launchUrl();
    	ob= new RadioButton();
    }
    @Test(priority=0)
    public void clickclose() throws InterruptedException 
    {
    	ob.clickClose();
    	
    }
    @Test(priority=1)
    public void clickonpractice() throws InterruptedException {
    	ob.clickPractice();
    }
    
    @Test(priority=2)
    public void clickonElement() throws InterruptedException {
    	ob.clickElement();
    }
    @Test(priority=3)
    public void clickonradiobtn() throws InterruptedException {
    	ob.clickRadioBtnTab();
    }
    @Test(priority=4)
    public void clickonyesbtn() throws InterruptedException {
    	ob.clickonyes();
    }
    
    
}
