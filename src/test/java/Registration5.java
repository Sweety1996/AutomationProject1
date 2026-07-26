import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration5 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		driver.findElement(By.id("input-email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("sweety123");
		driver.findElement(By.id("login_button_kapoor1")).click();
	}

}
