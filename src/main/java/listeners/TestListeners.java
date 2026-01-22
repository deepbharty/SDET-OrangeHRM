package listeners;

import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ScreenshotUtil;

public class TestListeners implements ITestListener {


    public void onTestSuccess(ITestResult result){

        String testName=result.getMethod().getMethodName();
        ScreenshotUtil.takeScreenshot(testName,"PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName=result.getMethod().getMethodName();
        ScreenshotUtil.takeScreenshot(testName,"FAIL");
    }
}
