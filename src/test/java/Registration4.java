import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration4 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		driver.findElement(By.id("input-firstname")).sendKeys("Sweety");
		driver.findElement(By.id("input-lastname")).sendKeys("Baghwar");
		driver.findElement(By.id("input-email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("input-telephone")).sendKeys("8327177232");
		driver.findElement(By.id("input-password")).sendKeys("sweety123");
		Thread.sleep(5000);
		driver.findElement(By.id("newsletter-yes")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("k_kapoor_check_box")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("k_kapoor_developer_button")).click();
		
		
	}

}
