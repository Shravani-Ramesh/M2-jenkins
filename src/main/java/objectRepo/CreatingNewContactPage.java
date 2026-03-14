package objectRepo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CreatingNewContactPage {
	
	@FindBy(xpath="//input[@name='firstname']")
	private WebElement firstNameTextField;
	
	@FindBy(xpath="//input[@name='lastname']")
	private WebElement lastNameTextField;

	@FindBy(xpath="//input[@id='title']")
	private WebElement titleTextField;

	@FindBy(xpath="//input[@name='department']")
	private WebElement departmentTextField;

	@FindBy(xpath="//input[@name='email']")
	private WebElement emailTextField;

	@FindBy(xpath="//input[@name='mobile']")
	private WebElement mobileTextField;

	@FindBy(name="mailingcity")
	private WebElement mailingCityTextField;

	@FindBy(name="mailingstate")
	private WebElement mailingStateTextField;
	
	@FindBy(name="mailingcountry")
	private WebElement mailingCountryTextField;
	
	@FindBy(xpath="//input[@title='Save [Alt+S]']")
	private WebElement saveButton;
	
	
	public CreatingNewContactPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
		}


	public WebElement getFirstNameTextField() {
		return firstNameTextField;
	}


	public WebElement getLastNameTextField() {
		return lastNameTextField;
	}


	public WebElement getTitleTextField() {
		return titleTextField;
	}


	public WebElement getDepartmentTextField() {
		return departmentTextField;
	}


	public WebElement getEmailTextField() {
		return emailTextField;
	}


	public WebElement getMobileTextField() {
		return mobileTextField;
	}


	public WebElement getMailingCityTextField() {
		return mailingCityTextField;
	}


	public WebElement getMailingStateTextField() {
		return mailingStateTextField;
	}


	public WebElement getMailingCountryTextField() {
		return mailingCountryTextField;
	}


	public WebElement getSaveButton() {
		return saveButton;
	}
	/**
	 * This is a business library to create a new contact
	 * @param FName
	 * @param lName
	 * @param title
	 */
	
	public void creatingNewContact(String FName , String lName, String title) {
		getFirstNameTextField().sendKeys(FName);
		getLastNameTextField().sendKeys(lName);
		getTitleTextField().sendKeys(title);
		getSaveButton().click();
		
		}
	/**
	 * This is a business library to create a new contact
	 * @param lName
	 * @param dept
	 * @param email
	 * @param mob
	 */
	public void creatingNewContact(String lName, String dept, String email,String mob) {
      getLastNameTextField().sendKeys(lName);
      getDepartmentTextField().sendKeys(dept);
      getEmailTextField().sendKeys(email);
      getMobileTextField().sendKeys(mob);
	}
	/**
	 * This is a business library to create a new contact
	 * @param lName
	 * @param dept
	 * @param email
	 * @param mailingCity
	 * @param mailingState
	 * @param mailingCountry
	 */
	
	public void creatingNewContact(String lName, String dept,String email,String mailingCity,String mailingState,String mailingCountry) {
		 getLastNameTextField().sendKeys(lName);
	      getDepartmentTextField().sendKeys(dept);
	      getEmailTextField().sendKeys(email);
	      getMailingCityTextField().sendKeys(mailingCity);
	      getMailingStateTextField().sendKeys(mailingState);
	      getMailingCountryTextField().sendKeys(mailingCountry);
	      getSaveButton().click();
	}

}