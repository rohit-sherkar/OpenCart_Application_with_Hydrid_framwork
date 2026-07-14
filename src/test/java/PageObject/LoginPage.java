package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

	public LoginPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@id='input-email']")
	WebElement emailA;
	
	@FindBy(xpath="//input[@id='input-password']")
	WebElement passL;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement lgnBtn;
	
	public void setEmail(String email) {
		emailA.sendKeys(email);
	}
	
	public void setPass(String Pass) {
		passL.sendKeys(Pass);
	}
	
	public void lgn() {
		lgnBtn.click();
	}
}
