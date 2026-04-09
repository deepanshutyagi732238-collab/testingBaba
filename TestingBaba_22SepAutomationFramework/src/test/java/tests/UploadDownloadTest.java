package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseLibrary.baseLibrary;
import pages.UploadDownloadPage;

public class UploadDownloadTest extends baseLibrary{
	
		UploadDownloadPage ob;
		 @BeforeTest
		    public void setupbrowser() {
		        launchUrl();
		    	ob= new UploadDownloadPage();
		    }
		   @Test(priority=0)
		   public void clickonclose() throws InterruptedException {
			   ob.clickClose();
		   }
		   @Test(priority=1)
		   public void clickonpractice() throws InterruptedException {
			   ob.clickPractice();
		   }
		   @Test(priority=2)
		   public void clickonelements() throws InterruptedException {
			   ob.clickElement();
		   }
		  @Test(priority=3)
		  public void clickonuploadbtn() throws InterruptedException
		  {
			  ob.clickUploadDownloadBtn();
		  }
		  
}
