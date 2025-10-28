package pageEvents;

import pageObjects.LoginPageElements;
import utils.ElementFetch;

public class PIPN4Page {

	ElementFetch ele = new ElementFetch();

	public void loginV4() {
		
		ele.getWebElement("XPATH", LoginPageElements.username).sendKeys("userqa16@ipn.mx");
		ele.getWebElement("XPATH", LoginPageElements.password).sendKeys("Pruebas1");
		
	}

}
