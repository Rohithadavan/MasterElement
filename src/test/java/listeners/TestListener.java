package listeners;

import base.BaseTest;
import org.testng.ITestListener;
import org.testng.ITestResult;
import utilities.ScreenshotUtil;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

        Object currentClass = result.getInstance();

        BaseTest testClass = (BaseTest) currentClass;

        ScreenshotUtil.captureScreenshot(testClass.driver, result.getName());

        System.out.println("Test Failed");
    }
}