package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class OpenCartMyAccountPage extends BaseClass {

	public OpenCartMyAccountPage(WebDriver driver) {
		super(driver);
	}

	@FindBy(xpath = "//h2[text()='My Account']")
	WebElement myAccount;

	@FindBy(xpath = "//div[@class='list-group']//a[text()='Logout']")
	WebElement logoutLink;

	public boolean myAccountPage() {
		if (myAccount.isDisplayed()) {
			return true;
		}
		return false;
	}

	public void clickLogout() {
		logoutLink.click();
	}

}
