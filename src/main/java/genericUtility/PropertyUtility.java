package genericUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
/**
 * This is an utility class to perform data driven from Properties file
 * @author Shravani
 * @version 02--2-26
 */

public class PropertyUtility {
	/**
	 * This is a utility method to fetch data from Properties File
	 * @param key
	 * @return
	 * @throws IOException
	 */
	public String getDataFromProperties(String key) throws IOException {
        FileInputStream fis=new FileInputStream(IPathUtility.propertiesPath);
        Properties prop = new Properties();
        prop.load(fis);
        String value = prop.getProperty(key);
        return value;
	}
	/**
	 * This is a utility method to write data to properties file
	 * @param key
	 * @param value
	 * @param message
	 * @throws IOException
	 */
	public void writeDataToPropertiesFile(String key , String value, String message) throws IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Shravani R\\Desktop\\Data.properties");
		Properties prop = new Properties();
		prop.load(fis);
		prop.setProperty(key,value);
		FileOutputStream  fos = new FileOutputStream("C:\\Users\\Shravani R\\Desktop\\Data.properties");
		prop.store(fos, message);
	}
}
