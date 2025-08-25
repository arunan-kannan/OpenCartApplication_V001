package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.OpenCartHomePage;
import pageObjects.OpenCartLoginPage;
import pageObjects.OpenCartMyAccountPage;
import testBase.BaseClass;
import utilities.ExcelDataProvidersClass;

public class TC002_LoginDataDrivenTest extends BaseClass {

	@Test(dataProvider = "LoginDetails", dataProviderClass = ExcelDataProvidersClass.class, groups = {"DataDriven"})
	public void verify_LoginDDT(String loginEmail, String loginPassword, String isMyAcc) throws InterruptedException {
		logger.info("************** Started TC002_LoginDataDrivenTest **************");
		OpenCartHomePage homePage = new OpenCartHomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();
		// Thread.sleep(3000);

		OpenCartLoginPage loginPage = new OpenCartLoginPage(driver);
		loginPage.enterLoginEmail(loginEmail);
		Thread.sleep(3000);
		loginPage.enterLoginPassword(loginPassword);
		loginPage.clickLoginButton();

		Thread.sleep(3000);
		OpenCartMyAccountPage myAccPage = new OpenCartMyAccountPage(driver);
		// myAccPage.clickLogout();
		boolean isAccountPage = myAccPage.myAccountPage();
		if (isMyAcc.equalsIgnoreCase("valid")) {
			if (isAccountPage == true) {
				myAccPage.clickLogout();
				logger.info("---> test paased");
				Assert.assertTrue(true);
			} else {
				logger.error("--->Test Failed");
				Assert.assertTrue(false);
			}
		}
		if (isMyAcc.equalsIgnoreCase("Invalid")) {
			if (isAccountPage == true) {
				myAccPage.clickLogout();
				logger.error("--->Test Failed");
				Assert.assertTrue(false);
			} else {
				logger.info("---> test paased");
				Assert.assertTrue(true);
			}
		}
		logger.info("***************** Finished TC002_LoginDataDrivenTest ***************");
	}
}
