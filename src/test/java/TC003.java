import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class TC003 {

	@Test
	public void LogicCart() {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.get("https://logicnextgen.com/projects/logiccart/upload/");
	driver.manage().window().maximize();
	}
	
	@Test
	public void LogicTutorial() {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/tutorials/");
		driver.manage().window().maximize();
	}

}
