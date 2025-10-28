package qa.tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import com.aventstack.extentreports.MediaEntityBuilder;

import base.BaseTest;
import pageEvents.HomePageEvents;
import pageEvents.LoginPageEvents;
import pageEvents.PIPN4Page;
import utils.ElementFetch;

public class SISS_Test extends BaseTest{
	
	ElementFetch ele = new ElementFetch();
	HomePageEvents homePage = new HomePageEvents();
	LoginPageEvents loginPage = new LoginPageEvents();
	PIPN4Page v4Page = new PIPN4Page();
	
	  @Test
	  public void testSISS() {
		  
		  
		  
			TakesScreenshot ts = (TakesScreenshot) driver;
			String base64Screenshot = ts.getScreenshotAs(OutputType.BASE64);
			logger.info("Signing into LoginPage", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

			v4Page.loginV4();
				  
			TakesScreenshot ts1 = (TakesScreenshot) driver;
			String base64Screenshot1 = ts.getScreenshotAs(OutputType.BASE64);
			logger.info("Verifying if Login text is present or not", MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

  }
}
