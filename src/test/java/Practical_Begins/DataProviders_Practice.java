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

public class DataProviders_Practice {

WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	}
	
	@Test(dataProvider="logintestdata")
	public void Login(String firstname, String lastname, String email, String telephone, String password)throws InterruptedException {
		
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys(firstname);
		driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys(lastname);
		driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys(email);
		driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys(telephone);
		driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys(password);
//		driver.findElement(By.id("k_kapoor_check_box")).click();
//		Thread.sleep(3000);
		
		Thread.sleep(5000);
		
		WebElement checkbox = driver.findElement(By.id("k_kapoor_check_box"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView({behavior:'instant', block:'center'});",checkbox);
		Thread.sleep(4000);
		checkbox.click();
		
		driver.findElement(By.id("k_kapoor_developer_button")).click();
		Thread.sleep(3000);
		
		
		
//		driver.findElement(By.id("login_button_kapoor1")).click();
//		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//span[normalize-space()='My Account']")).isDisplayed();
		Thread.sleep(5000);

		WebElement logoutBtn = driver.findElement(By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].click();", logoutBtn);
		Thread.sleep(3000);
		
	}
	
	@AfterClass
	public void tearDown() throws InterruptedException {
		Thread.sleep(2000);
	driver.close();
	}
	
	
	
	@DataProvider(name="logintestdata")
	Object[][] loginData(){
		
		Object data[][] = { 
				
				{"Sweety", "Baghwar", "sweet@gmail.com", "1234567898", "sweet23"},
				{"Vivek", "Baghwar", "vivek@gmail.com", "9899114713", "vivek23"},
				{"Bhalu", "Baghwar", "bhalu@gmail.com", "9899114711", "bhalu123"},
				{"Winston", "Baghwar", "winston@gmail.com", "9899116714", "winston12"},
				
				//question : after vivek data, the account got created and then the window got closed, the 3rd data 
				//did not get a chance to get updated.
				
		};

		return data;
}
}
