package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class UploadDownloadPage extends baseLibrary {
	UploadDownloadPage ob;
	{
		  PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//button[text()='×']")
	  private WebElement close;

	  @FindBy(xpath = "//a[@href='newdemo.html']")
	  private WebElement practice;

	  @FindBy(xpath = "//button[@data-target='#elements']")
	  private WebElement element;
	  @FindBy(xpath = "//a[@href=\"#tab_8\"]")
	  private WebElement Uploadbtn;
	  @FindBy(xpath = "//a[@href=\"https://drive.google.com/uc?export=download&id=1mjDWT2YEebgC6SQv6YXD-Jw7_Yl3Wrwo\"]")
	  private WebElement downloadbtn;
	  @FindBy(xpath = "//input[@id=\"File1\"]")
	  private WebElement uploadBtn;
	  
	  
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
	   public void clickUploadDownloadBtn() throws InterruptedException {
		   	Thread.sleep(2000);
		   	Uploadbtn.click();
		   }
	 public void clickonupload() {
		 normalclickelement(uploadBtn);

		 
	 }
}
