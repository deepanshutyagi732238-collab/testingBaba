package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseLibrary.baseLibrary;
import pages.ButtonsPage;

public class ButtonsTest extends baseLibrary {
	
	       ButtonsPage ob;
	
	        @BeforeTest
		    public void setupbrowser() {
		        launchUrl();
		    	ob= new ButtonsPage();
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
		   public void clickonbuttons() throws InterruptedException {
			ob.clickonbuttons();   
		   
		   }
		   @Test(priority=4)
		   public void doubleclick() {
			   ob.doubleclick();
		   }
		   @Test(priority=5)
		   public void rightclick() {
			   ob.rightclick();
		   }
		   @Test(priority=6)
		   public  void normalclick() {
			   ob.normalclick();
		   }
		   
		    


}
