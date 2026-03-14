package testNG;

import org.testng.Assert;
import org.testng.annotations.Ignore;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;


@Listeners(genericUtility.ListenersImplementation.class)
public class TestNGPractice {
 //    @Ignore //it is used ignore a particular method and it is annotation)
	
	@Test(priority = 1 /* 1.enabled = false 2. invocationCount = 0 ( it is an attribute and it is used to ignore the partivular method */ )
	public void createUser() {
		System.out.println("User created");
		}
     
	@Test(priority = 2, dependsOnMethods = {"deleteUser"})
	public void modifyUser() {
		System.out.println("User modified");
		}
	
	
	@Test(priority = 3)
	public void deleteUser() {
		Assert.fail(); // annotation
		System.out.println("User deleted");
      }
}
