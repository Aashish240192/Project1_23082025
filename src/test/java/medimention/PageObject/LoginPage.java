package medimention.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends PageFact 
{

	public LoginPage(WebDriver driver) 
	{
		super(driver);
		
	}
	
	@FindBy(id="UserUsername")
	WebElement logUsername;
	
	@FindBy(id="UserPassword")
	WebElement logPassword;


	@FindBy(xpath="//button[@type='submit']/span")
	WebElement logBtn;
	
	
	public void enterUname(String loguname)
	{
		logUsername.sendKeys(loguname);;
	}
	
	public void enterPassword(String logpaswd)
	{
		logPassword.sendKeys(logpaswd);
	}
	
	
	public void clickLogBtn()
	{
		logBtn.click();
	}
	
}
