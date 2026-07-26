import java.time.Duration;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;


public class Login_logj42 {

	public Logger logger; // Used for Log4j2
	
	@Test
	public void Login() {
		logger = LogManager.getLogger(this.getClass());// Log4j2
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		logger.info("URL launch done");

		driver.findElement(By.id("input-email")).sendKeys("winston@gmail.com");
		logger.info("Email entered successfully");
		driver.findElement(By.id("input-password")).sendKeys("Baghwar12");
		logger.info("Password entered successfully.");
		driver.findElement(By.id("login_button_kapoor1")).click();
		logger.info("Login button clicked successfully.");
	}
}
