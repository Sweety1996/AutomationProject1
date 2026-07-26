import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC005 {

	@Test(priority=1)
	public void Register() //function creation
	{
		System.out.println("Registration page launched.");

	}
	
	@Test(priority=2)
	public void Login() {
		System.out.println("Login page launched.");
	}
	
	@BeforeMethod
	public void BrowserLunched() {
		System.out.println("Browser launched.");
	}

}
