package testNG;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HardLevelAssertion {
	@Test
	public void strictLevelComparisonHardAssertion() {
		String expectedCity = "Mysore";
		String actualCity = "Mysuru";
		System.out.println("Strict Level Hard Assertion starts");
		Assert.assertEquals(actualCity, expectedCity);
		System.out.println("String Level hard Assertion ends");
	}
	@Test
	public void containsLevelComparisonhardAssertion() {
		}
	
}
