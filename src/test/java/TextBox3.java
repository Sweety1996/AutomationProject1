import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.github.bonigarcia.wdm.managers.ChromeDriverManager;

public class TextBox3 {

	public static void main(String[] args) {


		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/textbox.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("fullname")).sendKeys("Sweety Baghwar");
		driver.findElement(By.id("email")).sendKeys("juslin.lama@gmail.com");
		driver.findElement(By.id("address")).sendKeys("Sec-50/A Block/Noida");
		driver.findElement(By.id("password")).sendKeys("sweet123");
		
		
		
	}

}
