package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import reports.ExtentManager;
import reports.ExtentTestManager;
import utilities.ScreenshotUtil;

import java.io.File;

public class TestListeners implements ITestListener {

    private static ExtentReports extent = ExtentManager.getExtent();

    // 🔹 Runs ONCE before execution starts
    @Override
    public void onStart(ITestContext context) {
        deleteOldScreenshots();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(
                result.getMethod().getMethodName()
        );
        ExtentTestManager.setTest(test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentTestManager.getTest().pass("Test Passed");

        ScreenshotUtil.takeScreenshot(testName, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {

        String testName = result.getMethod().getMethodName();

        ExtentTestManager.getTest().fail(result.getThrowable());

        String screenshotPath =
                ScreenshotUtil.takeScreenshot(testName, "FAIL");

        if (screenshotPath != null) {
            ExtentTestManager.getTest()
                    .addScreenCaptureFromPath(screenshotPath);
        }
    }

    @Override
    public void onFinish(ITestContext context) {
        extent.flush();
        ExtentTestManager.unload();
    }

    // 🔹 Helper method to clean screenshots
    private void deleteOldScreenshots() {
        File screenshotDir = new File("target/ExtentReport/screenshots");

        if (screenshotDir.exists()) {
            for (File file : screenshotDir.listFiles()) {
                file.delete();
            }
            System.out.println("🧹 Old screenshots deleted");
        }
    }
}
