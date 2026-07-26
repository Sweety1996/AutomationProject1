import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RightClick {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/buttons.php");
		driver.manage().window().maximize();
		Actions action = new Actions(driver);
		WebElement rightBtn1 = driver.findElement(By.id("rightBtn"));
		action.contextClick(rightBtn1).perform();
	}

}
