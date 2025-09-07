package pageobjectdemo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class WithoutPageFactory 
{
	
	WebDriver driver;
	
	WithoutPageFactory(WebDriver driver)
	{
		this.driver=driver;
	}
	
	
	By txtuser = By.name("username");
	By txtpswd = By.name("password");
	By loginBtn = By.xpath("//button[@type='submit']");
	
	
	void setUser(String user)
	{
		driver.findElement(txtuser).sendKeys(user);
	}
	
	void setPwd(String pwd)
	{
		driver.findElement(txtpswd).sendKeys(pwd);
	}
	
	void clickLoginBtn()
	{
		driver.findElement(loginBtn).click();
	}
	
	
	
	
	
	
	
	
	
	
}
