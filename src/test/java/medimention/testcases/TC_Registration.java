package medimention.testcases;

import org.testng.annotations.Test;

import medimention.PageObject.AccountPage;
import medimention.PageObject.EntryPage;
import medimention.PageObject.HomePage;
import medimention.PageObject.RegisterPage;

public class TC_Registration extends BaseClass
{
	@Test
	public void accReg()
	{
		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		AccountPage ap = new AccountPage(driver);
		
		String pass = randomString()+randomNumber();
		ep.clickHomeBtn();
		hp.clickLogin();
		hp.clickReg();
		rp.grpDropdwn();
		rp.optionDropdwn();
		rp.enterBusinessName(randomString());
		rp.enterUserName(randomString() + randomNumber());
		rp.enterEmailID(randomString()+"@aol.com");
		rp.enterPassword(pass);
		rp.enterPassword1(pass);
		rp.clickCheckBox();
		rp.clickRegisterBtn();
		ap.getAccHeader();
		ap.getBName();
		System.out.println(ap.getAccHeader());
		System.out.println(ap.getBName());
		
	}
	

}
