package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class registerPage extends BasePage {
	
	
	public registerPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(xpath="//input[@name='firstname']")
	WebElement fName;
	
	@FindBy(xpath="//input[@name='lastname']")
	WebElement lName;
	
	@FindBy(xpath="//input[@name='email']")
	WebElement txtemail;
	
	@FindBy(xpath="//input[@name='telephone']")
	WebElement txttel;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement txtpassword;
	
	@FindBy(xpath="//input[@name='confirm']")
	WebElement txtconfirm;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement txtagree;
	
	@FindBy(xpath="//input[@value='Continue']")
	WebElement Continue;

	@FindBy(xpath="//h1[normalize-space()='Your Account Has Been Created!']")
	WebElement msgConfirmation;
	
	
	
	
	
	
	
	public void enterFirstName(String firstName) {
		fName.sendKeys(firstName);
		
	}
	
	public void enterLastName(String lastName) {
		lName.sendKeys(lastName);
		
	}
	
	public void enterEmail(String email) {
		txtemail.sendKeys(email);
		
	}
	
	public void enterTel(String tel) {
		txttel.sendKeys(tel);
		
	}
	
	public void enterPass(String pass) {
		txtpassword.sendKeys(pass);
		
	}
	
	public void enterConfirm(String confirm) {
		txtconfirm.sendKeys(confirm);
		
	}
	
	public void btmAgree() {
		txtagree.click();
	}
	
	public void conti() {
		Continue.click();
		
	}
	
	public String getConfirmationMsg() {
		try {
			return (msgConfirmation.getText());
		}catch(Exception e) {
			return  (e.getMessage());
		}
	}
	

	
	
	
	
}
