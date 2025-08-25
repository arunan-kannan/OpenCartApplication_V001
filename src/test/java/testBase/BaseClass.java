package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

/*
 * this class contains reusable methods in test case classes
 */
public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	public Properties p;

	@BeforeClass(groups = { "Sanity", "Regression", "Master", "DataDriven" })
	@Parameters({ "OS", "browser" })
	public void initialSetup(String operatingSystem, String browserName) throws IOException {

		logger = LogManager.getLogger(this.getClass());
		// Loading config.properties file
		FileReader filePath = new FileReader("../AutomationFrameworkProject3/src/test/resources/config.properties");
		p = new Properties();
		p.load(filePath);
		//System.out.println(p.getProperty("execution_env"));
		if (p.getProperty("execution_env").equalsIgnoreCase("remote")) {
			DesiredCapabilities capabilities = new DesiredCapabilities();

			switch (operatingSystem.toLowerCase()) {
			case "windows":
				capabilities.setPlatform(Platform.WIN11);
				break;
			case "linux":
				capabilities.setPlatform(Platform.LINUX);
				break;
			case "mac":
				capabilities.setPlatform(Platform.MAC);
				break;
			default:
				System.out.println("OS is not macthing....");
				return;
			}

			switch (browserName.toLowerCase()) {
			case "chrome":
				capabilities.setBrowserName("chrome");
				break;
			case "edge":
				capabilities.setBrowserName("MicrosoftEdge");
				break;
			case "firefox":
				capabilities.setBrowserName("firefox");
				break;
			default:
				System.out.println("Browser is not macthing....");
				return;
			}
			driver = new RemoteWebDriver(new URL("http://localhost:4444/wd/hub"), capabilities);
		}

		if (p.getProperty("execution_env").equalsIgnoreCase("local")) {

			switch (browserName.toLowerCase()) {
			case "chrome":
				driver = new ChromeDriver();
				break;
			case "edge":
				driver = new EdgeDriver();
				break;
			case "firefox":
				driver = new FirefoxDriver();
				break;
			default:
				System.out.println("Invalid browser option...");
				return;
			}
		}

		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		// driver.get("https://tutorialsninja.com/demo/index.php");
		// Loading app url from config.properties file
		driver.get(p.getProperty("appUrl"));
		driver.manage().window().maximize();
	}

	@AfterClass(groups = { "Sanity", "Regression", "Master" })
	public void tearDown() {
		driver.quit();
	}

	public String randomString() {
		String randomAlphabetic = RandomStringUtils.randomAlphabetic(5);
		return randomAlphabetic;
	}

	public String randomNumber() {
		String randomNumeric = RandomStringUtils.randomNumeric(3);
		return randomNumeric;
	}

	public String randomAlphaNumeric() {
		String randomAlphabetic1 = RandomStringUtils.randomAlphabetic(5);
		String randomNumeric1 = RandomStringUtils.randomNumeric(3);
		return (randomAlphabetic1 + "_" + randomNumeric1);
	}

	public String captureScreen(String tName) throws IOException {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		TakesScreenshot captureErrorScreen = (TakesScreenshot) driver;
		File sourceFile = captureErrorScreen.getScreenshotAs(OutputType.FILE);
		String targetFilePath = "../AutomationFrameworkProject2/screenshots/" + tName + "-" + timeStamp + ".png";
		File targetFile = new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}

}
