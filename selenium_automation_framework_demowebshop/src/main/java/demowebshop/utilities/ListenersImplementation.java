package demowebshop.utilities;

import java.io.IOException;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

public class ListenersImplementation implements ITestListener{

	@Override
	public void onTestStart(ITestResult result) {
		Reporter.log(result.getName()+ " Test Started", true);
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		Reporter.log(result.getName()+ " Test passed", true);
	}

	@Override
	public void onTestFailure(ITestResult result) {
		Reporter.log(result.getName()+ " Test failed", true);
	}

	@Override
	public void onTestSkipped(ITestResult result) {
		Reporter.log(result.getName()+ " Test skipped", true);
		try {
			ScreenshotUtility.takeScreenshotOfWebPage(result.getName());
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	@Override
	public void onStart(ITestContext context) {
		Reporter.log(context.getName()+ " Test excution Started", true);
	}

	@Override
	public void onFinish(ITestContext context) {
		Reporter.log(context.getName()+ " Test excution finished", true);
	}

}
