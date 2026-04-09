package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import baseLibrary.baseLibrary;

public class TextBoxPage extends baseLibrary{
	
	public TextBoxPage(){

	  PageFactory.initElements(driver, this);
}

@FindBy(xpath="//button[text()='×']")
private WebElement close;

@FindBy(xpath="//a[@href='newdemo.html']")
private WebElement practice;

@FindBy(xpath="//button[@data-target='#elements']")
private WebElement element;

@FindBy(xpath="//a[text()='text box']")
private WebElement Textbox;

@FindBy(xpath="//*[@id=\"fullname1\"]")
private WebElement fullname;

@FindBy(xpath="//*[@id=\"fullemail1\"]")
private WebElement email;

@FindBy(xpath="//*[@id=\"fulladdresh1\"]")
private WebElement currentaddress;

@FindBy(xpath="//*[@id=\"paddresh1\"]")
private WebElement permanentaddress;

@FindBy(xpath="//*[@onclick=\"return validateform()\"]")
private WebElement submit;



public void clickonclose() throws InterruptedException 
{   
Thread.sleep(2000);

close.click();
}

public void clickonpractice() throws InterruptedException
{
	Thread.sleep(2000);
practice.click();
}

public void clickonelement() throws InterruptedException
{
	Thread.sleep(2000);
element.click();
}

public void clickonTextbox() throws InterruptedException
{
	Thread.sleep(2000);
Textbox.click();
}

public void sendkeyonfullname() 
{
	
  fullname.sendKeys("deepanshu");	
}

public void sendkeysemail()
{
  email.sendKeys("deepanshutyagi7322@gmail.com");
	
	
}

public void sendkeycurrentaddress()

{
currentaddress.sendKeys("B-264 defence enclave meerut.");	
}

public void sendkeyspermanentaddress()
{
permanentaddress.sendKeys("B-264 defence enclave meerut.");	
}
public void submit() throws InterruptedException
{
	Thread.sleep(2000);
	submit.click();
}



}

