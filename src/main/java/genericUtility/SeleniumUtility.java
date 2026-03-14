package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import com.google.common.io.Files;

/**
 * This is an Utility class Which has Functionality from Selenium Library
 * @author Shravani R
 * @@version 26-02-09
 */

public class SeleniumUtility {
	/**
	 * This is generic method to  access a web Application
	 * @param 
	 * @param url
	 */
	
    public void accessApplication(WebDriver driver,String url) {
		driver.get(url);	
		
	}
    /**
     * This is generic method to  access a maximize a window
     * @param driver
     */
    public void maximizeWindow(WebDriver driver) {
    	driver.manage().window().maximize();
    	
    }
    /**
     * This is generic method to  provide implicit wait
     * @param driver
     * @param maxTime
     */
    
    public void implicitWait(WebDriver driver,int maxTime) {
    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(maxTime));
    	
    }
    //////////********Handling mouse Actions***********////////////////
    
    /**
     *  This is generic method to  perform mouse hovering actions on a element
     * @param driver
     * @param element
     */
    public void mouseHoveringAction(WebDriver driver, WebElement element) {
         Actions act = new Actions(driver);
         act.moveToElement(element).perform();
    }
    /**
     * This is generic method to  perform right click actions on a element
     * @param driver
     * @param element
     */
    public void rightClickAction(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.contextClick(element).perform();
    }
    /**
     * This is generic method to  perform double click actions on a element
     * @param driver
     * @param element
     */
    public void doubleClickAction(WebDriver driver, WebElement element) {
        Actions act = new Actions(driver);
        act.doubleClick(element).perform();
    }
    
    ///////////***************Handlinf DropDown **************//////////////////////////
    /**
     *  This is generic method to select an option in a dropdown by using index 
     * @param dropdownEle
     * @param index
     */
    public void selectOptionsByIndex(WebElement dropdownEle,int index) {
       Select sel = new Select(dropdownEle);
       sel.selectByIndex(index);
       }
    /**
     * This is generic method to select an option in a dropdown by using value attribute
     * @param dropdownEle
     * @param value
     */
    public void selectOptionsByValue(WebElement dropdownEle,String value) {
        Select sel = new Select(dropdownEle);
        sel.selectByValue(value);
        }
    /**
     *This is generic method to select an option in a dropdown by using visibleText 
     * @param dropdownEle
     * @param visibleText
     */
    public void selectOptionsByVisibleText(WebElement dropdownEle,String visibleText) {
        Select sel = new Select(dropdownEle);
        sel.selectByVisibleText(visibleText);
        }
    ///////////////**************Handling alert popups*************///////////////////
   /**
    * This is generic method to accept an alert popup
    * @param driver
    */
    public void acceptAlert(WebDriver driver) {
    	driver.switchTo().alert().accept();
    	}
    /**
     * This is generic method to cancel an alert popup
     * @param driver
     */
    public void cancelAlert(WebDriver driver) {
    	driver.switchTo().alert().dismiss();
    }
    
   ////////////**********Taking Screenshot of WebPage*********//////////////
    public String captureScreenshot (WebDriver driver ,String screenshotName) throws IOException {
		TakesScreenshot ts= (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
    	File dest = new File(".\\ScreenShot\\"+screenshotName+".png");
    	Files.copy(src, dest);
    	return dest.getAbsolutePath();     // used in Listeners
    	}
    
     
}
