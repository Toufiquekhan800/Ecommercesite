package utils;


import EcommerceSite.BaseClass;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentReportManager implements ITestListener {
    public ExtentSparkReporter sparkReport;
    public ExtentReports extent;
    public ExtentTest test;

    String repName;

    public void onStart(ITestContext testContext){
        String timeStamp =
                new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());

        repName = "Test-Report-" + timeStamp + ".html";

        sparkReport = new ExtentSparkReporter(
                System.getProperty("user.dir") + "\\reports\\" + repName);

        sparkReport.config().setDocumentTitle("Automation Report");
        sparkReport.config().setReportName("Ecommerce Testing");
        sparkReport.config().setTheme(Theme.DARK);

        extent = new ExtentReports();
        extent.attachReporter(sparkReport);

        extent.setSystemInfo("Application", "Ecommerce");
    }

    @Override
    public void onTestStart(ITestResult result) {
        test = extent.createTest(result.getName());
    }

//    @Override
//    public void onTestSuccess(ITestResult result) {
//        test.pass("Test Passed");
//    }


    public void onTestSuccess(ITestResult result){
        test = extent.createTest(result.getTestClass().getName());
        test.log(Status.PASS, result.getName());
    }

    public void onTestFailure(ITestResult result){
        test = extent.createTest(result.getTestClass().getName());
        test.log(Status.FAIL, result.getName());

        try {
            String scrrenshotImagePath = new BaseClass().Capturescreenshoot(result.getName());
            test.addScreenCaptureFromPath(scrrenshotImagePath);
        }catch (IOException e){
            e.printStackTrace();
        }
    }

    public void onFinish (ITestContext testContext){
        extent.flush();

        String pathOfExtentReport = System.getProperty("user.dir") + "\\reports\\" + repName;
        File extentreport = new File(pathOfExtentReport);

        try {
            Desktop.getDesktop().browse(extentreport.toURI());
        }
        catch (Exception e1){
            e1.printStackTrace();
        }
    }

}
