package baseUtil;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import pages.LoginPage;

public class BaseClass {

	public WebDriver driver;
	public LoginPage loginPage;

	@BeforeMethod

	public void setUp() {
		System.setProperty("webdriver.chrome.driver", "/usr/local/bin/chromedriver");
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
		driver.get("https://enthrallit.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		 loginPage = new LoginPage(driver);

	}
	
	@AfterMethod
	
	public void tearUp() {
		driver.quit();
	}

}
