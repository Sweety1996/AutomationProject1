package Practical_Begins;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC012_DataProviders2 {

    
	WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test(dataProvider="logintestdata")
	public void Login(String email, String password) throws InterruptedException {
		
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.id("input-password")).sendKeys(password);
		driver.findElement(By.id("login_button_kapoor1")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//h1[normalize-space()='My Account']")).isDisplayed();
		Thread.sleep(5000);
		
     	WebElement logoutBtn = driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
		Thread.sleep(3000);
		
	}
	
	@AfterClass
	public void tearDown() {
	driver.close();
	}
	
	
	
	@DataProvider(name="logintestdata")
	Object[][] loginData(){
		
		Object data[][] = { 
				
				{"kundan@gmail.com", "123456" }, 
				{"amit@gmail.com", "1234567" },
				{"juslinlama@gmail.com", "Sweet123"},
				{"veronica@gmail.com", "veronica@123"},
				{"vivek@gmail.com", "08765765"},

		};

		return data;
}
}
