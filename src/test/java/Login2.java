import java.sql.DriverManager;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login2 {

	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.findElement(By.name("firstName")).sendKeys("Sweety");
		driver.findElement(By.name("lastName")).sendKeys("Ariella");
		driver.findElement(By.name("phone")).sendKeys("76856432");
		driver.findElement(By.id("userName")).sendKeys("ariellab@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("Dakshin Latabari");
		driver.findElement(By.name("city")).sendKeys("Hamilton");
		driver.findElement(By.name("state")).sendKeys("West Bengal");
		driver.findElement(By.name("postalCode")).sendKeys("735214");
		driver.findElement(By.id("email")).sendKeys("ariella@gmail.com");
		driver.findElement(By.name("password")).sendKeys("1234fgh");
		driver.findElement(By.name("confirmPassword")).sendKeys("1234fgh");
		

	}

}
