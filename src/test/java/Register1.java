import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Register1 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-firstname")).sendKeys("Sweety");
		driver.findElement(By.id("input-lastname")).sendKeys("Ariella");
		driver.findElement(By.id("input-email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("8328177272");
		driver.findElement(By.id("input-password")).sendKeys("sweety567");
		driver.findElement(By.id("newsletter-yes")).click();
	}

	

}

