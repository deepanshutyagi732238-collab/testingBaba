package baseLibrary;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import applicationUtility.Applicationutility;

import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class baseLibrary implements Applicationutility {
    public static WebDriver driver;  

    public void launchUrl() {
        System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");
        driver = new ChromeDriver();
        driver.get("https://www.testingbaba.com/old/");
        driver.manage().window().maximize();
    }

	@Override
	public void doubleclickelement(WebElement ele) {
		Actions act = new Actions(driver);
		act.doubleClick(ele).perform();
	}

	@Override
	public void normalclickelement(WebElement ele) {
		Actions act = new Actions(driver);
		act.click(ele).perform();
		
	}

	@Override
	public void Rightclickelement(WebElement ele) {
		Actions act = new Actions(driver);
		act.contextClick(ele).perform();
		
	}

	@Override
	public void navigatetoNewtab (int index) {
		Set<String> set = driver.getWindowHandles();
		ArrayList<String> handles = new ArrayList<>(set);
		driver.switchTo().window(handles.get(index));
		}

	@Override
	public void uploadfile(String path) {
		try {
			StringSelection sel=new StringSelection(path);
			Clipboard clipboard=Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(sel, null);
			
			Robot rob=new Robot();
			rob.delay(500);
			rob.keyPress(KeyEvent.VK_CONTROL);
			rob.keyPress(KeyEvent.VK_V);
			rob.keyRelease(KeyEvent.VK_V);
			rob.keyPress(KeyEvent.VK_CONTROL);
			rob.delay(500);
			rob.keyRelease(KeyEvent.VK_ENTER);
			rob.delay(500);
			rob.keyRelease(KeyEvent.VK_ENTER);
		}
		catch (Exception e) {
			System.out.println("Issue in Upload File :n"+e);
		}
		
	}
}
