package tesyCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC__006 extends BaseClass{
	
	@Test(groups = {"Smoke"})
	public void CON_003() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContacts();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnContactIcon();
		String lName = eUtil.getSingleCellDataFromExcel("Contacts", 7, 1);
		String dept = eUtil.getSingleCellDataFromExcel("Contacts", 7, 2);
		String email = eUtil.getSingleCellDataFromExcel("Contacts", 7, 3);
		String mCity = eUtil.getSingleCellDataFromExcel("Contacts", 7, 4);
		String mState = eUtil.getSingleCellDataFromExcel("Contacts", 7, 5);
		String mCountry = eUtil.getSingleCellDataFromExcel("Contacts", 7,6);
        CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
        cncp.creatingNewContact(lName, dept, email, mCity, mState, mCountry);
    }
}
