package pageobjectdemo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;

public class LoginTest
{
	WebDriver driver;
	
	@BeforeClass
	void setUp()
	{
		
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(8));
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		driver.manage().window().maximize();
		
	}
	@Test
	void testLogin()
	{
		//WithoutPageFactory wpf = new WithoutPageFactory(driver); 
		WithPageFactory wpf = new WithPageFactory(driver);
		wpf.setUser("Admin");
		wpf.setPwd("admin123");
		wpf.clickLoginBtn();
	}
	
	@AfterClass
	void tearDown()
	{
		driver.quit();
	}
	
	
	
	
	
	
	

}
