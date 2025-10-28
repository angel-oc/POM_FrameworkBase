package qa.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import org.testng.annotations.Test;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;
import utils.ElementFetch;

public class Testcase1 extends BaseTest{
	
	ElementFetch ele = new ElementFetch();
	HomePageEvents homePage = new HomePageEvents();
	LoginPageEvents loginPage = new LoginPageEvents();

	@Test
	public void sampleMethodForEnteringCredentials() {
		

		TakesScreenshot ts = (TakesScreenshot) driver;
		String base64Screenshot = ts.getScreenshotAs(OutputType.BASE64);
		logger.info("Signing into LoginPage", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
		homePage.signInButton();
		TakesScreenshot ts1 = (TakesScreenshot) driver;
		String base64Screenshot1 = ts.getScreenshotAs(OutputType.BASE64);
		logger.info("Verifying if Login text is present or not", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
		loginPage.verifyIfLoginPageIsLoaded();
		TakesScreenshot ts2 = (TakesScreenshot) driver;
		String base64Screenshot2 = ts.getScreenshotAs(OutputType.BASE64);
		logger.info("Enter the credentials", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
		loginPage.enterCredentials();
		
		
  }
}
