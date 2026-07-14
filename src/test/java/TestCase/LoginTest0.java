package TestCase;

import static org.testng.Assert.ARRAY_MISMATCH_TEMPLATE;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.LoginPage;
import PageObject.MyAccountPage;
import PageObject.homePage;
import TestBase.BaseTest;

public class LoginTest0 extends BaseTest {
	@Test(groups={"Sanity","Master"})
	public void verify_login() {
		logger.info("****Starting Login test ****");
		try {
		//homepage
		homePage hp=new homePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		//login
		LoginPage lgn=new LoginPage(driver);
		lgn.setEmail(p.getProperty("email"));
		lgn.setPass(p.getProperty("password"));
		lgn.lgn();
		
		//MyAccountpage
		MyAccountPage myAP=new MyAccountPage(driver);
		boolean targetPage=myAP.isMyAccountPageExists();
		
//		Assert.assertEquals(targetPage,true, "Login failed");
		Assert.assertTrue(targetPage);
		}
		catch (Exception e) {
			Assert.fail();
		}
		
		logger.info("****Finished Login test ****");
		
		
	}

}
