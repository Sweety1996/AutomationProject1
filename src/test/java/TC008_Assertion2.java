import org.testng.Assert;
import org.testng.annotations.Test;


public class TC008_Assertion2 {

	@Test
	public void testTitle()
	{
		
		String exp_title ="Logic Nextgen";
		
		String act_title ="Logic Nextgen111";
		

		//this is the correct method to test, if else was only to show that it doesn't work.
		Assert.assertEquals(exp_title, act_title);
		
		
	}
}
