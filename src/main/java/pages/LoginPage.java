package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//*[contains (text(), 'Login/Signup')]") // linktext
	WebElement login;

	@FindBy(xpath = "//input[@id='id_username']") // id
	WebElement userId;

	@FindBy(xpath = "//input[@id='password']") // id
	WebElement password;

	@FindBy(xpath = "//button[@id='loginBtn']") // xpath
	WebElement loginButton;

	public void loginWeb() throws InterruptedException {
		login.click();
		Thread.sleep(3000);
		userId.sendKeys("saifmahmud.pm@gmail.com");
		Thread.sleep(3000);
		password.sendKeys("Sum11226!");
		Thread.sleep(3000);
		loginButton.click();
	}
}
