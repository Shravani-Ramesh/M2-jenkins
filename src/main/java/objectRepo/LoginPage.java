package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	/**
	 * This is a login page POM class
	 * @author Shravani R
	 * @version 26-02-11
	 */
	//LOCATING THE WEBELEMENTS
	
	@FindBy(name="user_name")
	private WebElement userNameTextField;

	@FindBy(xpath = "//input[@type='password']")
	private WebElement passwordTextField;
	
	@FindBy(id="submitButton")
	private WebElement loginButton;
	
	// INITIALIZING THE WEBELEMENT
	
	public  LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
		
	}
	// PUBLIC GETTERS

	public WebElement getUserNameTextField() {
		return userNameTextField;
	}

	public WebElement getPasswordTextField() {
		return passwordTextField;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	//UTILIZING THE WEBELEMENTS
	/**
	 * 	This is a business library used to perform login operation to applications 
     * @param username
	 * @param password
	 */
	public void loginToApplication(String username , String password){
		getUserNameTextField().sendKeys(username);
		getPasswordTextField().sendKeys(password);
		getLoginButton().click();
		
	}
}
