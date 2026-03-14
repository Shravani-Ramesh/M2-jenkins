package practice;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import genericUtility.PropertyUtility;

public class FetchingDataFromPropertyUsingPropertyUtlity {

	public static void main(String[] args) throws IOException {
		PropertyUtility pUtility= new PropertyUtility();
		String Url =	pUtility.getDataFromProperties("url");
        String UN  = pUtility.getDataFromProperties("username");
        System.out.println(Url);
        System.out.println(UN);
        WebDriver driver = new ChromeDriver();
        driver.get(Url);
        
      // write Data to Properties File
        pUtility.writeDataToPropertiesFile("email", "robin@gmail.com", "email updated");
       
        
        
	}

}
