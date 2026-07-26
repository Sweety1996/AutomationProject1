import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ConfirmBox1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/alerts.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("ConfirmBox1")).click();
		Thread.sleep(5000);
        Alert alert2 = driver.switchTo().alert();
        alert2.dismiss();
        Thread.sleep(5000);
	}

}
