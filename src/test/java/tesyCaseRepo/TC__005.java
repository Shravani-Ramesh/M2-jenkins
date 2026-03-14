package tesyCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.ContactsPage;
import objectRepo.CreatingNewContactPage;
import objectRepo.HomePage;

public class TC__005 extends BaseClass{
	
	@Test(groups = {"Regression"})
	public void CON_002() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnContacts();
		ContactsPage cp = new ContactsPage(driver);
		cp.clickOnContactIcon();
		String lName = eUtil.getSingleCellDataFromExcel("Contacts",4 , 1);
		String dept = eUtil.getSingleCellDataFromExcel("Contacts",4 , 2);
		String email = eUtil.getSingleCellDataFromExcel("Contacts",4 , 3);
		String mob = eUtil.getSingleCellDataFromExcel("Contacts",4 , 4);
		CreatingNewContactPage cncp = new CreatingNewContactPage(driver);
		cncp.creatingNewContact(lName, dept, email, mob);
   }

}
