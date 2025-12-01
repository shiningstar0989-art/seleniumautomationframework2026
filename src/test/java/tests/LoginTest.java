package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;

public class LoginTest extends BaseTest{
	
	@Test
	public void testValidLogin()
	{
		LoginPage loginPage= new LoginPage(driver);
		loginPage.enterusername("administrator");	
		loginPage.enterpassword("admin");
		loginPage.clicklogin();
		System.out.println("The Title of the Page is : "+driver.getTitle());
		Assert.assertEquals(driver.getTitle(), "iTrak");
				
	}

}
