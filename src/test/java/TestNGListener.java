import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestNGListener implements ITestListener {

	@Override
	public void onTestStart(ITestResult result) {
		
		System.out.println("Test case is going to execute");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		System.out.println("Test case is Passed");
	}

	@Override
	public void onTestFailure(ITestResult result) {
		//use screenshot function to capture the failed page
		System.out.println("Test case is failed");
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		
		System.out.println("Test case is Skip the test");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		
	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		
	
	}

	@Override
	public void onStart(ITestContext context) {
		System.out.println("Before Everything");
	}

	@Override
	public void onFinish(ITestContext context) {
		System.out.println("After Everything");
	}


}
