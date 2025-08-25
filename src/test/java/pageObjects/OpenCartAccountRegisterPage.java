package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartAccountRegisterPage extends BaseClass {

	public OpenCartAccountRegisterPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//input[@id='input-firstname']")
	WebElement txtFirstName;

	@FindBy(xpath = "//input[@id='input-lastname']")
	WebElement txtLastName;

	@FindBy(xpath = "//input[@id='input-email']")
	WebElement txtEmail;

	@FindBy(xpath = "//input[@id='input-telephone']")
	WebElement txtTelePhone;

	@FindBy(xpath = "//input[@id='input-password']")
	WebElement txtPassword;

	@FindBy(xpath = "//input[@id='input-confirm']")
	WebElement txtConfirmPassword;

	@FindBy(xpath = "//input[@name='agree']")
	WebElement txtPrivacyPolicy;

	@FindBy(xpath = "//input[@type='submit']")
	WebElement btnContinue;

	@FindBy(xpath = "//h1[text()='Your Account Has Been Created!']")
	WebElement msgConfirmation;

	public void setFirstName(String fName) {
		txtFirstName.sendKeys(fName);
	}

	public void setLastName(String lName) {
		txtLastName.sendKeys(lName);
	}

	public void setEmail(String email) {
		txtEmail.sendKeys(email);
	}

	public void setTelephone(String tPhone) {
		txtTelePhone.sendKeys(tPhone);
	}

	public void setPassword(String pwd) {
		txtPassword.sendKeys(pwd);
	}

	public void setConfirmPassword(String confirmPwd) {
		txtConfirmPassword.sendKeys(confirmPwd);
	}

	public void clickPrivacyPolicy() {
		txtPrivacyPolicy.click();
	}

	public void clickContinue() {
		// Solution 1
		btnContinue.click();
		/*
		 * //Solution 2 btnContinue.submit(); //Solution 3 Actions act = new
		 * Actions(driver); act.moveToElement(btnContinue).click().perform(); //Solution
		 * 4 JavascriptExecutor jse = (JavascriptExecutor) driver;
		 * jse.executeScript("argument[0].click()",btnContinue); //Solution 4
		 * WebDriverWait myWait = new WebDriverWait(driver, Duration.ofSeconds(10));
		 * myWait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
		 */
	}

	public String getConfirmationMessage() {
		try {
			return (msgConfirmation.getText());
		} catch (Exception e) {
			return (e.getMessage());
		}
	}

}
