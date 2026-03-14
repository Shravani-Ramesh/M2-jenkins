package genericUtility;

import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.safari.SafariDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;

import objectRepo.HomePage;
import objectRepo.LoginPage;

public class BaseClass {

	public ExcelUtility eUtil = new ExcelUtility(); // this are
	public SeleniumUtility sUtil = new SeleniumUtility();// global
	public PropertyUtility pUtil = new PropertyUtility();
	public WebDriver driver;// level
	public static WebDriver sDriver;

	@BeforeSuite(alwaysRun = true)
	public void bsConfig() {
		System.out.println("create DD connection");
	}

	@Parameters("browser")
	@BeforeClass(alwaysRun = true)
	public void bcConfig(@Optional("chrome") String BROWSER) throws IOException {
		if (BROWSER.equals("edge"))
			driver = new EdgeDriver();
		else if (BROWSER.equals("chrome")) {
			driver = new ChromeDriver();
		} else if (BROWSER.equals("firefox")) {
			driver = new FirefoxDriver();
		} else if (BROWSER.equals("safari")) {
			driver = new SafariDriver();
		} else
			driver = new ChromeDriver();
		sDriver = driver; // used for Liteners
		sUtil.maximizeWindow(driver);
		sUtil.implicitWait(driver, 20);
		String URL = pUtil.getDataFromProperties("url");
		sUtil.accessApplication(driver, URL);
		System.out.println("Browser Launched SuccessFully");
	}

	@BeforeMethod(alwaysRun = true)
	public void bmConfig() throws IOException {
		String UN = pUtil.getDataFromProperties("username");
		String PWD = pUtil.getDataFromProperties("password");
		LoginPage lp = new LoginPage(driver);
		lp.loginToApplication(UN, PWD);
		System.out.println("Login done Succesfully");
	}

	@AfterMethod(alwaysRun = true)
	public void amConfig() {
		HomePage hp = new HomePage(driver);
		hp.logoutOperation(driver);
		System.out.println("Logout done SuccesFUlly");
	}

	@AfterClass(alwaysRun = true)
	public void acConfig() {
		driver.quit();
		System.out.println("Browser Closed succesfully");
	}

	@AfterSuite(alwaysRun = true)
	public void asConfig() {
		System.out.println("DB connection closed");
	}

}
