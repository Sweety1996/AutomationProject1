import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll_And_Screenshot {

	public static void main(String[] args) throws IOException, InterruptedException {

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.zomato.com/");
		
		TakesScreenshot screenshot = (TakesScreenshot)driver; 
		File source = screenshot.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source, new File("C:\\Screenshot\\picture1.png"));
		System.out.println("picture1 is captured");
		
		Thread.sleep(8000);

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("window.scrollBy(0,2000)");
		
		Thread.sleep(3000);
		TakesScreenshot screenshot1 = (TakesScreenshot)driver; 
		File source1 = screenshot1.getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(source1, new File("C:\\Screenshot\\picture2.png"));
		System.out.println("picture2 is captured");
	}

}
