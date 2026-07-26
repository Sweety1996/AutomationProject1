import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class LoginTest {

	@BeforeTest
    public void beforeTest() {
        System.out.println("Launch Browser");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("Open Login Page");
    }

    @Test
    public void login() {
        System.out.println("Login Test");
    }

}
