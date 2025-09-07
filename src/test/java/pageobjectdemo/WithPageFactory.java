package pageobjectdemo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WithPageFactory
{
	
	WebDriver driver;
	
	WithPageFactory(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);	
		
	}
	
	
	@FindBy(name="username")
	WebElement txtuser;
	
	@FindBy(name="password")
	WebElement txtpswd;
	
	@FindBy(xpath="//button[@type='submit']")
	WebElement loginBtn;
	
	void setUser(String user)
	{
		txtuser.sendKeys(user);
	}
	
	void setPwd(String pwd)
	{
		txtpswd.sendKeys(pwd);
	}
	
	void clickLoginBtn()
	{
		loginBtn.click();
	}
	
	

}
