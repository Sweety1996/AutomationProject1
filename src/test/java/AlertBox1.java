import org.openqa.selenium.By;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AlertBox1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/alerts.php");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.id("SimpleAlerts1")).click();
		Alert alert1 = driver.switchTo().alert();
		
		Thread.sleep(5000);
		System.out.println(alert1.getText());
		alert1.accept();
		

		
	}

}
