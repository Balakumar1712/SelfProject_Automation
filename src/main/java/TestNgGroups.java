import org.testng.annotations.Test;

public class TestNgGroups {

		@Test(groups = {"Smoke", "Regression"})
		public  void SignUp() 
		{
		System.out.println("SignUp");
		}
		
		@Test(groups = {"Sanity"})
		public void login() 
		{
		System.out.println("login");	
		}
		
		@Test(groups = {"Regression"})
		public void SearchProduct() 
		{
			System.out.println("SearchProduct");	
		}
	
		@Test(groups = {"Sanity"})
		public void AddCart() 
		{
			System.out.println("AddCart");	
		}
		
		@Test(groups = {"Regression"})
		public void SignOut() 
		{
			System.out.println("SignOut");	
		}
	
}
