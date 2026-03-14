package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import genericUtility.SeleniumUtility;
/**
 * This is a Home Page POM class
 * @author Shravani R
 * @version 26-02-12
 */
public class HomePage {
	
	@FindBy(xpath="//td[@class='tabUnSelected']/a[text()='Leads']")// lead
	private WebElement leadsMenu;
	
	@FindBy(xpath="//a[text()='Contacts']")// contacts
	private WebElement ContactsMenu;
	
	@FindBy(xpath="//img[@src='themes/softed/images/user.PNG']")
	private WebElement accountIcon;
	
	@FindBy(xpath="//a[text()='Sign Out']")// logou
	private WebElement signoutOption;
	
	public HomePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getLeadsMenu() {
		return leadsMenu;
	}

	public WebElement getContactsMenu() {
		return ContactsMenu;
	}

	public WebElement getAccountIcon() {
		return accountIcon;
	}

	public WebElement getSignoutOption() {
		return signoutOption;
	}
	/**
	 * This is a Business Library to click on Leads menu
	 */
	public void clickOnLeadsMenu() {
		getLeadsMenu().click();
	}
	/**
	 * This is a Business Library to click on contacts menu
	 */
	public void clickOnContacts() {
		getContactsMenu().click();
	}
	/**
	 * This is a Business Library to perform logout operation
	 */
	 public void logoutOperation(WebDriver driver) {
		 SeleniumUtility sUtil = new SeleniumUtility();
		 sUtil.mouseHoveringAction(driver , getAccountIcon());
		 getSignoutOption().click();
		

	
	

}
}
