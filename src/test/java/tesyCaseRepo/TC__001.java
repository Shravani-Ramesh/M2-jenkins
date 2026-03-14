package tesyCaseRepo;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;

@Listeners(genericUtility.ListenersImplementation.class)
public class TC__001 extends BaseClass {
	int i = 1;

    @Test(groups = {"Regression ", "Sanity"},retryAnalyzer=genericUtility.RetryAnalyzerImplementation.class)
	public void LE_001() throws EncryptedDocumentException, IOException {
	HomePage hp = new HomePage(driver);
	hp.clickOnLeadsMenu();
	LeadsPage lp = new LeadsPage(driver);
	lp.clickOnCreateNewLeadIcon();
	if(i<=3) {
		i++;
		Assert.fail();
	}

	String fName = eUtil.getSingleCellDataFromExcel("leads", 1, 1);
	String lName = eUtil.getSingleCellDataFromExcel("leads", 1, 2);
	String company = eUtil.getSingleCellDataFromExcel("leads", 1, 3);
	CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
	cnlp.creatingNewLead(fName, lName, company);

    }
}
