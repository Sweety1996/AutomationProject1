import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login4 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/login.php?");
		driver.manage().window().maximize();
		driver.findElement(By.id("exampleInputEmail1")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("exampleInputPassword1")).sendKeys("sweet321");
		driver.findElement(By.id("exampleCheck1")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("buttoncheck1")).click();
	}

}
