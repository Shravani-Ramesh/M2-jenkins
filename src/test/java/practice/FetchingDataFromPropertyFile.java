package practice;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FetchingDataFromPropertyFile {

	public static void main(String[] args) throws IOException {
		FileInputStream fis= new FileInputStream("C:\\Users\\Shravani R\\Desktop\\Data.properties");//object creation for this class
		Properties prop=new Properties();
		prop.load(fis);
		String URL = prop.getProperty("url");
		String USERNAME = prop.getProperty("username");
		System.out.println(URL);
		System.out.println(USERNAME);
		WebDriver driver = new ChromeDriver();
		driver.get(URL);
		
		

	}

}
