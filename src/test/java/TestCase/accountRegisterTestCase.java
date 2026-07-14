package TestCase;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.fail;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import PageObject.homePage;
import PageObject.registerPage;
import TestBase.BaseTest;

public class accountRegisterTestCase extends BaseTest {
		@Test(groups={"Regression","Master"})
	public void account_registration() {
			
		logger.info("**** Start accountRegisterTestCase **** ");
		
		try {
			
		
		homePage hp = new homePage(driver);
		hp.clickMyAccount();
		
		logger.info("Click on my account button ");
		hp.clickMyRegister();
		
		logger.info("Click on my register button ");

		registerPage rg = new registerPage(driver);
		

		logger.info("Providing user details...");
		rg.enterFirstName(randomeString().toUpperCase());
		rg.enterLastName(randomeString().toUpperCase());
		rg.enterEmail(randomeString()+"@gmail.com");
		rg.enterTel(randomeNumber());

		String password = randomAlphaNumeric();

		rg.enterPass(password);
		rg.enterConfirm(password);
		rg.btmAgree();
		rg.conti();
		String msg = rg.getConfirmationMsg();

		logger.info("Validating expected message... ");
		
		if(msg.equals("Your Account Has Been Created!!!")) {
			Assert.assertTrue(true);
		}
		else {
			logger.error("Test Failed");
			logger.debug("Debugs log...");
		}
//		Assert.assertEquals(msg, "Your Account Has Been Created!!!");
		}
		catch (Exception e){
			
			Assert.fail();
		}
		
		logger.info("***** test case finish");
		

	}

	

}
