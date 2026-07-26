import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC006 {
	
	WebDriver driver;
	
	@BeforeMethod
	public void BrowserLaunched() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser Launched.");
	}

	@Test(priority=1)
	public void Register() {
	
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		System.out.println("Registration page launched");
	}
	
	@Test(priority=2)
	public void Login() {
	
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
	    System.out.println("Login done.");
	}

	}


