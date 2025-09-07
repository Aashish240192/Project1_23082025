package medimention.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountPage extends PageFact
{

	public AccountPage(WebDriver driver)
	{
		super(driver);
	}
	
	
	@FindBy(xpath="//a[@class='navbar-brand']/small")
	WebElement AccHead;
	
	@FindBy(id="DetailName")
	WebElement BName;
	
	@FindBy(xpath="//li[@class='green']//i[contains(@class,'fa-caret')]")
	WebElement Drop;
	
	@FindBy(xpath="//i[@class='ace-icon fa fa-power-off']")
	WebElement logout;
	
	@FindBy(xpath="//h3[@class='panel-title d-purple white']")
	WebElement BusName;
	
	
	public String getAccHeader()
	{
		return AccHead.getText();
	}
	
	public String getBName()
	{
		return BName.getDomAttribute("value");
	}
	
	public void clickDrop()
	{
	  Drop.click();
	}
	
	public void clickLogOut()
	{
		logout.click();
	}
	
	public String getBusName()
	{
		return BusName.getText().toLowerCase();
	}
	
	

}
