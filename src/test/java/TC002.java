import org.testng.annotations.Test;

public class TC002 {

	@Test(priority=2)
	public void Login() {
		System.out.println("Login");
	}

	@Test(priority=1)
	public void Register() {
		System.out.println("Register");
	}
	
	@Test(priority=3)
	public void Dashboard() {
		System.out.println("Dashboard");
	}
	
	@Test(priority=4)
	public void Logout() {
		System.out.println("Logout");
	}
}
