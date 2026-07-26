import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Registration3 {

	public static void main(String[] args) throws InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.findElement(By.id("name")).sendKeys("Sweety Baghwar");
		driver.findElement(By.id("email")).sendKeys("sweety@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("7896543290");
		driver.findElement(By.id("textarea")).sendKeys("Sec 50, A-15, Noida.");
		driver.findElement(By.id("female")).click();
		driver.findElement(By.id("monday")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("tuesday")).click();
		Thread.sleep(3000);
		driver.findElement(By.id("wednesday")).click();
		
;		

}
}
