package testPages;

import org.testng.annotations.Test;

import baseUtil.BaseClass;

public class LoginPageTest extends BaseClass {

	@Test
	public void logInTest() throws InterruptedException {
		loginPage.loginWeb();
	} //h

}
