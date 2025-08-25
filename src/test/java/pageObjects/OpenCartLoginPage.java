package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartLoginPage extends BaseClass{
	
	public OpenCartLoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(xpath = "//input[@id='input-email']")
	WebElement loginEmail;
	
	@FindBy(xpath = "//input[@name='password']")
	WebElement loginPassword;
	
	@FindBy(xpath = "//input[@type='submit']")
	WebElement loginButton;
	
	public void enterLoginEmail(String email)
	{
		loginEmail.sendKeys(email);
	}
	
	public void enterLoginPassword(String pwd)
	{
		loginPassword.sendKeys(pwd);
	}
	
	public void clickLoginButton()
	{
		loginButton.click();
	}

}
