package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import testBase.BaseClass;
import pageObjects.OpenCartHomePage;
import pageObjects.OpenCartLoginPage;
import pageObjects.OpenCartMyAccountPage;

public class TC003_LoginTestPropertyFile extends BaseClass{
	
	@Test(groups = {"Regression", "Master"})
	public void verify_PropertyFileLogin() throws InterruptedException
	{
		logger.info("************** Started TC002_LoginDataDrivenTest **************");
		OpenCartHomePage homePage = new OpenCartHomePage(driver);
		homePage.clickMyAccount();
		homePage.clickLogin();
		Thread.sleep(3000);

		OpenCartLoginPage loginPage = new OpenCartLoginPage(driver);
		loginPage.enterLoginEmail(p.getProperty("usrName"));
		loginPage.enterLoginPassword(p.getProperty("usrPwd"));
		loginPage.clickLoginButton();
		
		OpenCartMyAccountPage myAccPage = new OpenCartMyAccountPage(driver);
		boolean isAccountPage = myAccPage.myAccountPage();
		Assert.assertEquals(isAccountPage, true);
		//Assert.assertTrue(true);
		
		logger.info("*************** finished TC003_LoginTestPropertyFile *************");

	}
	
	@Test(groups = {"Sanity","Master"})
	public void simpleTestCaseFor_GroupingConcept()
	{
		Assert.assertTrue(true);
	}
	
	@Test(groups = {"Regression","Master"})
	public void sampleTestCaseFor_GroupingConcept()
	{
		Assert.assertFalse(false);
	}

}
