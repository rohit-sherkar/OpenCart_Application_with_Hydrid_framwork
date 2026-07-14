package TestCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import PageObject.LoginPage;
import PageObject.MyAccountPage;
import PageObject.homePage;
import TestBase.BaseTest;
import Utilities.DataProviderClass;



public class LoginDataDrivernTestCase extends BaseTest {
	
	@Test(dataProvider="LoginData",dataProviderClass=DataProviderClass.class,groups="Datadriven")//getting data provider from difference class but supose dataprovider in same class that time does not need to add second pararmeter
	
	public void verify_loginDDT(String email,String pwd,String exp) {
		
	logger.info("*** Starting Login DDT test case ****");
	//homepage
	
	try {
	homePage hp=new homePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
			
	//login
	LoginPage lgn=new LoginPage(driver);
	lgn.setEmail(email);
	lgn.setPass(pwd);
	lgn.lgn();
			
	//MyAccountpage
	MyAccountPage myAP=new MyAccountPage(driver);
	boolean targetPage=myAP.isMyAccountPageExists();
	
	/*
	 Data is valid -> login sucess -> test pass -> logout
	 		    		login failed -> test fail
	 
	 Data is invalid -> login sucess -> test fail -> logout
	  					test fail -> test pass
	 
	 */
	
	if(exp.equalsIgnoreCase("Valid")) {
		if(targetPage==true) {
			myAP.clickLogOut();
			Assert.assertTrue(true);
			
		}
		else {
			Assert.assertTrue(false);
		}
	}
	if(exp.equalsIgnoreCase("Invalid")) {
		if(targetPage==true) {
			myAP.clickLogOut();
			Assert.assertTrue(false);
		}
		else {
			Assert.assertTrue(true);
		}
	}
	}catch (Exception e) {
		Assert.fail();
	}
	logger.info("*** Finish Login DDT test case ****");

	}
	
}
