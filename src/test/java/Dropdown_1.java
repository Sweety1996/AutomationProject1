import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Dropdown_1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		Select select = new Select(driver.findElement(By.name("country")));
		Thread.sleep(10000);
		select.selectByVisibleText("INDIA");
		Thread.sleep(5000);
		select.selectByVisibleText("CHINA");
		
//		Thread.sleep(time here), we use Thread.class sleep when we want to use some waiting time on elemenets etc

	}

}
