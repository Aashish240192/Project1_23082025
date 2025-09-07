package medimention.testcases;


import org.testng.annotations.Test;

import medimention.PageObject.AccountPage;
import medimention.PageObject.EntryPage;
import medimention.PageObject.HomePage;
import medimention.PageObject.RegisterPage;
import medimention.utilities.DataProviders;

public class TC_RegisterDDT extends BaseClass 
{
	
	@Test(dataProvider="RegisterData",dataProviderClass=DataProviders.class)
	public void accReg(String email ,String Bname,String Uname,String passw,String confPassw) throws InterruptedException
	{
		EntryPage ep = new EntryPage(driver);
		HomePage hp = new HomePage(driver);
		RegisterPage rp = new RegisterPage(driver);
		AccountPage ap = new AccountPage(driver);
		
		
		
		ep.clickHomeBtn();
		
		hp.clickReg();
		rp.grpDropdwn();
		rp.optionDropdwn();
		rp.enterBusinessName(Bname);
		rp.enterUserName(Uname);
		rp.enterEmailID(email);
		rp.enterPassword(passw);
		rp.enterPassword1(confPassw);
		rp.clickCheckBox();
		rp.clickRegisterBtn();
		
		Thread.sleep(5000);
		
		ap.getAccHeader();
		ap.getBName();
		System.out.println(ap.getAccHeader());
		System.out.println(ap.getBName());
		ap.clickDrop();
		ap.clickLogOut();
		
		hp.clickMediHead();
	}
	



}
