import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TC010_HardvsSoftAssertions {

	//@Test
		public void HardAssertions()
		{
			System.out.println("This is Hard Assertions");
			System.out.println("Testing 1");
			System.out.println("Testing 2");
			Assert.assertEquals("abc", "abc");
			System.out.println("Testing 3");
			System.out.println("Testing 4");
			
			
		}
		
		
		@Test
		public void SoftAssertions()
		{
			System.out.println("This is Soft Assertions");
			System.out.println("Testing 1");
			System.out.println("Testing 2");
			
			SoftAssert sa  = new SoftAssert();
			sa.assertEquals("abc", "abc123");


			System.out.println("Testing 3");
			System.out.println("Testing 4");
		
			
		    sa.assertAll();
			
		}
		

}
