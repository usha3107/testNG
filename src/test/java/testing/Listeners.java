package testing;

import org.testng.ITestListener;
import org.testng.ITestResult;

public class Listeners implements ITestListener {
    public void onTestStart(ITestResult result){
        System.out.println("Test Started");
    }
    public void onTestSuccess(ITestResult result){
        System.out.println("Test passed");
    }
    public void onTestFailure(ITestResult result){
        System.out.println("Test Failed");
    }
    public void onTestSkipped(ITestResult result){
        System.out.println("Test Skipped");
    }

}
