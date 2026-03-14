package genericUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
/**
 * This is a Utility class which stores the functionality from Java Library
 * @author Shravani R
 * @version 26-02-09
 */

public class JavaUtility {
	/**
	 * This is generic method to generate calendar details
	 * @param pattern
	 * @return
	 */
  public String getCalendarDetails(String pattern) {
	  Calendar cal = Calendar.getInstance();
	  Date d = cal.getTime();
	  SimpleDateFormat sdf = new SimpleDateFormat(pattern);
	  String value = sdf.format(d);
	  return value;
	}
  /**
   * This is a generic method to generate random numbers
   * @param bound
   * @return
   */
  
  public int generateRandomNumber(int bound) {
	  Random r = new Random();
	  int num = r.nextInt(bound);
	 return num;
	  
  }
}
