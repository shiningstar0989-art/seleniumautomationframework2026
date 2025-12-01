package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
	private WebDriver driver;
	private By UsernameTextBox=By.id("LogOn1_txtUserName");
	private By PasswordTextBox=By.id("LogOn1_txtPassword");
	private By LoginButton=By.id("LogOn1_LogInButton");
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver; 
	}
	
	public void enterusername(String username)
	{
		driver.findElement(UsernameTextBox).clear();
		driver.findElement(UsernameTextBox).sendKeys(username);
	}
	
	public void enterpassword(String password)
	{
		driver.findElement(PasswordTextBox).clear();
		driver.findElement(PasswordTextBox).sendKeys(password);
	}
	
	public void clicklogin()
	{
		
	}

}
