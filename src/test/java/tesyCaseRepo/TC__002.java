package tesyCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

public class TC__002 extends BaseClass {
     @Test(groups = {"Smoke"})
	public void Le__002() throws EncryptedDocumentException, IOException {
		HomePage hp = new HomePage(driver);
		hp.clickOnLeadsMenu();
		LeadsPage lp = new LeadsPage(driver);
		lp.clickOnCreateNewLeadIcon();
		String lName = eUtil.getSingleCellDataFromExcel("Leads", 4, 1);
		String company = eUtil.getSingleCellDataFromExcel("Leads", 4, 2);
		String title = eUtil.getSingleCellDataFromExcel("Leads", 4, 3);
		String leadsource = eUtil.getSingleCellDataFromExcel("Leads", 4, 4);
		String noOfEmp = eUtil.getSingleCellDataFromExcel("Leads", 4, 5);
		CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
		cnlp.creatingNewLead(lName, company, title, leadsource, noOfEmp);

	}
}
