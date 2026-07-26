import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MouseHover {

	public static void main(String[] args) {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/mousehover.php");
		driver.manage().window().maximize();
		Actions action = new Actions(driver);

		WebElement hoverButton = driver.findElement(By.id("MouserHover1"));

		action.moveToElement(hoverButton).perform();
	}

}
