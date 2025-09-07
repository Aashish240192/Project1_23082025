package medimention.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageFact
{

	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//a[text()='Join Us']")
	WebElement regBtn;
	
	@FindBy(xpath="//a[text()='Login']")
	WebElement loginBtn;
	
	@FindBy(xpath="//a[@class='navbar-brand']/small")
	WebElement mediHead;
	
	
	
	public void clickReg()
	{
		regBtn.click();
	}
	
	public void clickLogin()
	{
		loginBtn.click();
	}
	
	public void clickMediHead()
	{
		mediHead.click();
	}
	
	

}
