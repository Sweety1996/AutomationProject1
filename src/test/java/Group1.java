import org.testng.annotations.Test;

public class Group1 {

	@Test(groups={"Smoke", "Regression", "Sanity"})
	public void Login() {
		System.out.println("Login");

	}
	
	
	@Test(groups="Regression")
	public void Payment() {
		System.out.println("Payment");
	}
	
	
	@Test(groups={"Smoke", "Regression", "Sanity"})
	public void Logout() {
		System.out.println("Logout");
	}
	
	
	
	@Test(groups="Regression")
	public void ProfileUpdate() {
		System.out.println("Profile update");
	}
	
	
	@Test(groups="Regression")
	public void SearchProduct() {
		System.out.println("Search Product");
	}

}
