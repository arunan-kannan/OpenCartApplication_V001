package testCase;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.OpenCartAccountRegisterPage;
import pageObjects.OpenCartHomePage;
import testBase.BaseClass;

public class TC001_AccountRegistrationTest1 extends BaseClass{
	
	/*@Test
	public void verify_Account_Registration()
	{
		logger.info("***************** started TC001_AccountRegistrationTest1 *****************");
		OpenCartHomePage homePage = new OpenCartHomePage(driver);
		logger.info("--> Clicked on my account link");
		homePage.clickMyAccount();
		logger.info("--> clicked on register link");
		homePage.clickRegister();
		
		logger.info("--> Providing customer details");
		OpenCartAccountRegisterPage registerPage = new OpenCartAccountRegisterPage(driver);
		registerPage.setFirstName(randomString());
		registerPage.setLastName(randomString());
		registerPage.setEmail(randomAlphaNumeric()+"@gmail.com");
		registerPage.setTelephone(randomNumber());
		
		String password = randomAlphaNumeric();
		registerPage.setPassword(password);
		registerPage.setConfirmPassword(password);
		registerPage.clickPrivacyPolicy();
		registerPage.clickContinue();
		String confirmationMessage = registerPage.getConfirmationMessage();
		logger.info("--> Validate the confirmation message");
		Assert.assertEquals(confirmationMessage, "Your Account Has Been Created!");
	} */
	
// modified above code, added try catch block
	
	@Test(groups = {"Sanity","Master"})
	public void verify_Account_Registration() {
		logger.info("***************** started TC001_AccountRegistrationTest1 *****************");
		try {
			OpenCartHomePage homePage = new OpenCartHomePage(driver);
			logger.info("--> Clicked on my account link");
			homePage.clickMyAccount();
			logger.info("--> clicked on register link");
			homePage.clickRegister();

			logger.info("--> Providing customer details");
			OpenCartAccountRegisterPage registerPage = new OpenCartAccountRegisterPage(driver);
			registerPage.setFirstName(randomString());
			registerPage.setLastName(randomString());
			registerPage.setEmail(randomAlphaNumeric() + "@gmail.com");
			registerPage.setTelephone(randomNumber());

			String password = randomAlphaNumeric();
			registerPage.setPassword(password);
			registerPage.setConfirmPassword(password);
			registerPage.clickPrivacyPolicy();
			registerPage.clickContinue();
			String confirmationMessage = registerPage.getConfirmationMessage();
			logger.info("--> Validate the confirmation message");
			if (confirmationMessage.equals("Your Account Has Been Created!")) {
				Assert.assertTrue(true);
			} else {
				logger.error("Test Failed :(");
				logger.debug("debug.logs");
				Assert.assertTrue(false);
			}
		} catch (Exception e) {
			Assert.fail();
		}
		logger.info("***************** finished TC001_AccountRegistrationTest1 *****************");
	}

}
