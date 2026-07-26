import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticeForm1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/practice-form-1.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("validationCustom01")).clear();
		driver.findElement(By.id("validationCustom01")).sendKeys("Sweety");
		driver.findElement(By.id("validationCustom02")).clear();
		driver.findElement(By.id("validationCustom02")).sendKeys("Baghwar");
		driver.findElement(By.id("validationCustomUsername")).sendKeys("sweet");
		driver.findElement(By.id("validationCustom03")).sendKeys("Noida");
		Select se = new Select(driver.findElement(By.id("validationCustom04")));
		se.selectByVisibleText("Andhra Pradesh");
		driver.findElement(By.id("validationCustom05")).sendKeys("201301");
		driver.findElement(By.id("invalidCheck")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("kkapoor1")).click();
		
		
	}

}
