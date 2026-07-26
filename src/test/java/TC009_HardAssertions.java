import org.testng.Assert;
import org.testng.annotations.Test;

public class TC009_HardAssertions {

	@Test
	public void test()
	{
		//Assert.assertEquals("abc", "abc");
		
		//Assert.assertEquals("abc", "abcdef");
		
		//Assert.assertEquals(123, 123);
		//Assert.assertEquals(123, 1234);
		
		Assert.assertEquals("123", 123);
		
	}

}
