package tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import baseLibrary.baseLibrary;
import pages.checkbox;

public class checkboxtest extends baseLibrary {
	checkbox ob;

	@BeforeTest
	public void setupbrowser() {
		launchUrl();
		ob= new checkbox();
	}
	
	@Test(priority=0)
	public void clickonclose() throws InterruptedException {
		ob.clickonclose();
	}
	
	@Test(priority=1)
	public void clickonpractice()
	{
		ob.clickonpractice();
	}
	
	@Test(priority=2)
	public void clickonelement()
	{
		ob.clickonelement();
	}
	
	@Test(priority=3)
	public void clickoncheckbox() throws InterruptedException
	{
		ob.clickoncheckbox();
	}
	
	@Test(priority=4)
	public void clickonmobilecheckbox() throws InterruptedException
	{
		ob.clickonmobilecheck();
	}
	
	@Test(priority=5)
	public void clickonlaptop() 
	{
		ob.clickonlaptop();
	}
	
	@Test(priority=6)
	public void clickondesktop()
	{
		ob.clickondesktop();
	}
}