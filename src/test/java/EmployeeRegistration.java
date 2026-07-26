import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EmployeeRegistration {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/register.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("firstName")).sendKeys("Sweety");
		driver.findElement(By.id("lastName")).sendKeys("Baghwar");
		driver.findElement(By.id("username")).sendKeys("sweet");
		driver.findElement(By.id("email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("address")).sendKeys("Sector 50/ Noida.");
		driver.findElement(By.id("address2")).sendKeys("Dakshin latabari");
		Select select = new Select(driver.findElement(By.id("country")));
		Thread.sleep(5000);
		select.selectByVisibleText("INDIA");
		Select select1 = new Select(driver.findElement(By.id("state")));
		Thread.sleep(5000);
		select1.selectByVisibleText("Goa");
		Thread.sleep(5000);
		driver.findElement(By.id("zip")).sendKeys("201301");
		driver.findElement(By.id("ShippingAddressKapoor1")).click();
		driver.findElement(By.id("Debitcard1")).click();
		driver.findElement(By.id("cc-name")).sendKeys("SWEETY.");
		driver.findElement(By.id("cc-number")).sendKeys("12345678910");
		driver.findElement(By.id("cc-expiration")).sendKeys("07/2030");
		driver.findElement(By.id("cc-cvv")).sendKeys("6754");
		Thread.sleep(3000);
		driver.findElement(By.id("Checkout1")).click();
		
		
 
	}

}
