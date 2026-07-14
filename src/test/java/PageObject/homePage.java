package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class homePage extends BasePage{
	
	
	public homePage(WebDriver driver) {
		
		super(driver);
	}
	
	@FindBy(xpath="//span[normalize-space()='My Account']")
	WebElement myAcccount;
	
	
	@FindBy(xpath="//a[normalize-space()='Register']")
	WebElement myRegister;
	
	@FindBy(linkText="Login")
	WebElement linkLogin;

	public void clickMyAccount() {
		myAcccount.click();
	}

	public void clickMyRegister() {
		myRegister.click();
	}
	
	public void clickLogin() {
		linkLogin.click();
	}

}
