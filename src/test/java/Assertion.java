import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Assertion {

	String name = "Test";
	boolean valueTrue = true;
	boolean valueFalse = false;
	
	@Test
	public  void CheckEqual() {
	
		Assert.assertEquals(name, "Tes1t", "Not Matched");
	}
	
	@Test
	public  void CheckNotEqual() {
		
		Assert.assertNotEquals(name, "test");
	}
	
	@Test
	public  void AssertTrue() {
		
		Assert.assertTrue(valueTrue, "True");
	}
	
	@Test
	public  void Assertfalse() {
		
		Assert.assertFalse(valueFalse, "False");
	}
	
	SoftAssert softAssert = new SoftAssert();
	
	@Test
	public void soft() {
		
		softAssert.assertEquals(name, "Test");
		System.out.println("SoftAssert");
		softAssert.assertAll();
	}


}
