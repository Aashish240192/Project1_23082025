package medimention.PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class EntryPage extends PageFact
{
	
	public EntryPage(WebDriver driver) 
	{
		super(driver);
		
	}

	
	
	@FindBy(xpath="//a[text()='Home']")
	WebElement HomeBtn;
	
	public void clickHomeBtn()
	{
		HomeBtn.click();
	}
	
	
	
	
	
	

}
