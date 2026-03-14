package practice;

import genericUtility.JavaUtility;

public class FetchingCalendarDetailUsingJavaUtilty {

	public static void main(String[] args) {
		JavaUtility jUtil = new JavaUtility();
		String value=jUtil.getCalendarDetails("dd-MM=YYYY");
		System.out.println(value);
		String value1 = jUtil.getCalendarDetails("dd=MM=YYYY,hh-mm-ss");
		System.out.println(value1);
		
		// using Random method
		int number = jUtil.generateRandomNumber(10);
		System.out.println(number);

	}
	// monday 
}
