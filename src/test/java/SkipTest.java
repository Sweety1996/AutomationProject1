import org.testng.annotations.Test;

public class SkipTest {

	@Test
	public void Login() {
		System.out.println("Login");
	}
	
	//this is how we skip the test case.
	@Test(enabled=false)
	public void Payment() {
		System.out.println("Payment");
	}
	
	//and when we write true we can run this test also
//	@Test(enabled=true)
//	public void Payment() {
//		System.out.println("Payment");
//	}

	
	@Test
	public void Logout() {
		System.out.println("Logout");
	}
}
