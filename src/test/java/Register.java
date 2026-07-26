import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Register {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
		driver.findElement(By.name("firstName")).sendKeys("Sweety");
		driver.findElement(By.name("lastName")).sendKeys("Ariella");
		driver.findElement(By.name("phone")).sendKeys("9899114713");
		driver.findElement(By.id("userName")).sendKeys("sweetyhgf@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("Dakshin-Latabari, West-Bengal,India.");
		driver.findElement(By.name("city")).sendKeys("Hamiltongunj");
		driver.findElement(By.name("state")).sendKeys("West-Bengal");
		driver.findElement(By.name("postalCode")).sendKeys("735214");
		driver.findElement(By.id("email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.name("password")).sendKeys("abc735214");
		driver.findElement(By.name("confirmPassword")).sendKeys("abc735214");
		
		
	}

}
