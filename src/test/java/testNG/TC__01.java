package testNG;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ExcelUtility;
import genericUtility.PropertyUtility;
import genericUtility.SeleniumUtility;
import objectRepo.CreatingNewLeadPage;
import objectRepo.HomePage;
import objectRepo.LeadsPage;
import objectRepo.LoginPage;

public class TC__01 extends BaseClass {
    @Test
    public void m1() throws IOException {
//    	ExcelUtility eUtil = new ExcelUtility();
//    	PropertyUtility pUtil = new PropertyUtility();
//    	SeleniumUtility sUtil = new SeleniumUtility();
//    	WebDriver driver = new ChromeDriver();
//    	sUtil.maximizeWindow(driver);
//    	sUtil.implicitWait(driver, 15);
//        String URL = pUtil.getDataFromProperties("url");
//        String UN = pUtil.getDataFromProperties("username");
//        String PWD = pUtil.getDataFromProperties("password");
//        sUtil.accessApplication(driver, URL);
//        LoginPage lp = new LoginPage(driver);
//        lp.loginToApplication(UN, PWD);
        HomePage hp = new HomePage(driver);
        hp.clickOnLeadsMenu();
        LeadsPage lep= new LeadsPage(driver);
        lep.clickOnCreateNewLeadIcon();
        String fName = eUtil.getSingleCellDataFromExcel("Leads", 1, 1);
        String LName = eUtil.getSingleCellDataFromExcel("Leads", 1, 2);
        String company = eUtil.getSingleCellDataFromExcel("Leads", 1, 3);
        CreatingNewLeadPage cnlp = new CreatingNewLeadPage(driver);
        cnlp.creatingNewLead(fName, LName, company );
//        hp.logoutOperation(driver);
//        driver.quit();
    }
	
	
}
