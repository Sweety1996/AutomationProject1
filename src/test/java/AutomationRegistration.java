import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationRegistration {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/index.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("name")).sendKeys("Veronica");
		driver.findElement(By.name("email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("Female")).click();
		driver.findElement(By.id("mobile")).sendKeys("9899114713");
		driver.findElement(By.id("dob")).sendKeys("10-07-1998");
		driver.findElement(By.id("subjects")).sendKeys("English, Hindi, Maths");
		driver.findElement(By.id("Reading")).click();
		driver.findElement(By.id("address1")).sendKeys("Dakshin Latabari");
		Select select = new Select(driver.findElement(By.id("state")));
		Thread.sleep(5000);
		select.selectByVisibleText("Haryana");
		Select select1 = new Select(driver.findElement(By.id("city"))) ;
		Thread.sleep(5000);
		select1.selectByVisibleText("Meerut");

	}

}
