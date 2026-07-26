import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TextBox {

	public static void main(String[] args) {
       
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-firstname")).sendKeys("Sweety");
		driver.findElement(By.id("input-lastname")).sendKeys("Baghwar");
		driver.findElement(By.id("input-email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("8328177272");
		driver.findElement(By.id("input-password")).sendKeys("sweety@123");
		driver.findElement(By.id("input-confirm")).sendKeys("sweety@123");
	}
}
