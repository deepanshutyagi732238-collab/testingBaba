package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class LinksPage extends baseLibrary {
LinksPage ob;

{
	  PageFactory.initElements(driver, this);
}

@FindBy(xpath = "//button[text()='×']")
  private WebElement close;

  @FindBy(xpath = "//a[@href='newdemo.html']")
  private WebElement practice;

  @FindBy(xpath = "//button[@data-target='#elements']")
  private WebElement element;
  
  @FindBy(xpath="//a[@href=\"#tab_6\"]")
  private WebElement Linksbtn;
  @FindBy(xpath="//a[text()='Demo Page']")
  private WebElement demopage;
  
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
   public void clicklinks() throws InterruptedException {
	   	Thread.sleep(2000);
	   	Linksbtn.click();
	   }
   public void clickdemopage() throws InterruptedException {
	   	Thread.sleep(2000);
	   	demopage.click();
	   }
   public void clickonCloseNewTab() throws InterruptedException {
	   navigatetoNewtab(1);
	   Thread.sleep(2000);
	   close.click();
	   navigatetoNewtab(0);
   }
}

