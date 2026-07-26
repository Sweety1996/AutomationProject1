package testCases;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.RegisterPage;

public class RegisterTest {

	WebDriver driver;

	@BeforeMethod
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
	}

	@Test
	public void registerUser() throws InterruptedException {
		RegisterPage rp = new RegisterPage(driver);
		Thread.sleep(3000);
		rp.enterFirstName("Sweetie");
		Thread.sleep(3000);
		rp.enterLastName("Ariella");
		Thread.sleep(3000);
		rp.enterEmail("juslinn@gmail.com");
		rp.enterTelephone("9876543234");
		rp.enterPassword("sweety2");
		Thread.sleep(3000);
	}

	@AfterMethod
	public void tearDown() {

		driver.quit();

	}
}
