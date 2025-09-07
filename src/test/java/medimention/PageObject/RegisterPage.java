package medimention.PageObject;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterPage extends PageFact
{

	public RegisterPage(WebDriver driver) 
	{
		super(driver);
	}
	
	@FindBy(xpath="//button[@data-id='UserRole']")
	WebElement groupDropdown;
	
	@FindBy(xpath="//ul[@role='menu']/li")
	List<WebElement> options;
	
	@FindBy(id="DetailName")
	WebElement businessName;
	
	@FindBy(id="UserUsername")
	WebElement userName;
	
	@FindBy(id="UserEmail")
	WebElement emailID;
	
	@FindBy(id="UserPassword")
	WebElement userPassword;
	
	@FindBy(id="UserPassword1")
	WebElement userPassword1;
	
	@FindBy(xpath="//input[@type='checkbox']")
	WebElement checkBox;
	
	@FindBy(xpath="//button/span[text()='Register']")
	WebElement registerbtn;
	
	public void grpDropdwn()
	{
		groupDropdown.click();
	}
	
	public void optionDropdwn()
	{
		options.get(1).click();
	}
	
	public void enterBusinessName(String busName)
	{
		businessName.sendKeys(busName);
	}
	
	public void enterUserName(String uname)
	{
		userName.sendKeys(uname);
	}
	
	public void enterEmailID(String email)
	{
		emailID.sendKeys(email);
	}
	
	public void enterPassword(String pwd)
	{
		userPassword.sendKeys(pwd);
	}
	
	public void enterPassword1(String pwd1)
	{
		userPassword1.sendKeys(pwd1);
	}
	
	public void clickCheckBox()
	{
		checkBox.click();
	}
	
	public void clickRegisterBtn()
	{
		registerbtn.click();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
