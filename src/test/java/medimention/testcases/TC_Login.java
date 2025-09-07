package medimention.testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import medimention.PageObject.AccountPage;
import medimention.PageObject.EntryPage;
import medimention.PageObject.HomePage;
import medimention.PageObject.LoginPage;
import medimention.PageObject.RegisterPage;

public class TC_Login extends BaseClass
{
	@Test
	public void accLogin() throws InterruptedException
	{
		String pass = randomString()+randomNumber();
		String username = randomString()+randomNumber();
		String BusName = randomString();

		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		AccountPage ap = new AccountPage(driver);
		LoginPage lp = new LoginPage(driver);
		
		
		ep.clickHomeBtn();
		hp.clickReg();
		rp.grpDropdwn();
		rp.optionDropdwn();
		rp.enterBusinessName(BusName);
		rp.enterUserName(username);
		rp.enterEmailID(randomString()+"@aol.com");
		rp.enterPassword(pass);
		rp.enterPassword1(pass);
		rp.clickCheckBox();
		rp.clickRegisterBtn();
		
		Thread.sleep(2000);
		
		ap.clickDrop();
		ap.clickLogOut();
		
		hp.clickLogin();
		Thread.sleep(2000);
		lp.enterUname(username);
		lp.enterPassword(pass);
		lp.clickLogBtn();
		Thread.sleep(2000);
		ap.getBusName();
		
		Assert.assertEquals(BusName.toLowerCase(), ap.getBusName());
		

		
	}
	

}
