import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TextBox_2 {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/register");
//		driver.findElement(By.id("FirstName")).sendKeys("Sweety");
//		driver.findElement(By.id("LastName")).sendKeys("Baghwar");
		driver.findElement(By.id("FirstName")).sendKeys("Sweety");
		driver.findElement(By.id("LastName")).sendKeys("Baghwar");
	}

}
