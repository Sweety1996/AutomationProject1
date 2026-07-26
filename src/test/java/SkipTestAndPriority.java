import org.testng.annotations.Test;

public class SkipTestAndPriority {

	@Test(enabled=true,priority=1)
	public void Login() {
		System.out.println("Login");
	}
	
	
	@Test(enabled=true,priority=2)
	public void Payment() {
		System.out.println("Payment");
	}
	
	
	@Test(enabled=true,priority=3)
	public void Logout() {
		System.out.println("Logout");
	}

}
