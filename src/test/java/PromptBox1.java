import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PromptBox1 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/alerts.php");
		driver.manage().window().maximize();
        driver.findElement(By.id("PromptBox1")).click();
        Thread.sleep(9000);
        Alert alert3 = driver.switchTo().alert();
        Thread.sleep(9000);
        alert3.sendKeys("Sweety");
        alert3.accept();
        
}
}
