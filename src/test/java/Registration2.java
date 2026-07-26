import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration2 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.findElement(By.id("firstName")).sendKeys("Sweety");
		driver.findElement(By.id("lastName")).sendKeys("Baghwar");
		driver.findElement(By.id("userEmail")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("gender-radio-2")).click();
		driver.findElement(By.id("userNumber")).sendKeys("7896543987");
		driver.findElement(By.id("hobbies-checkbox-1")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("hobbies-checkbox-2")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("hobbies-checkbox-3")).click();
		
		
	}

}
