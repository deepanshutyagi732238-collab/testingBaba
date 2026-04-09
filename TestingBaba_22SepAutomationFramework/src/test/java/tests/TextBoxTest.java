package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseLibrary.baseLibrary;
import pages.TextBoxPage;

public class TextBoxTest extends baseLibrary {
	TextBoxPage ob;

	@BeforeTest
	public void setupbrowser() {
		launchUrl();
		ob= new TextBoxPage();
	}
	
	@Test(priority=0)
	public void clickonclose() throws InterruptedException {
		ob.clickonclose();
	}
	
	@Test(priority=1)
	public void clickonpractice() throws InterruptedException
	{
		ob.clickonpractice();
	}
	
	@Test(priority=2)
	public void clickonelement() throws InterruptedException
	{
		ob.clickonelement();
	}
	
	@Test(priority=3)
	public void clickonTextBox() throws InterruptedException
	{
		ob.clickonTextbox();
	}
	
	@Test(priority=4)
	public void sendkeysfullname()
	{
		ob.sendkeyonfullname();
	}
	@Test(priority=5)
	public void sendkeysemail() 
	{
		ob.sendkeysemail();
	}
	
	@Test(priority=6)
	public void sendkeyscurrentaddress()
	{
		ob.sendkeycurrentaddress();
	}
	
	@Test(priority=7)
	public void sendkeyspermanentaddress()
	{
		ob.sendkeyspermanentaddress();
	}
	
	@Test(priority=8) 
	public void submit() throws InterruptedException
	{
		ob.submit();
	}
	
	
}


