package tests;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class ScreenshotListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {

    	BaseTest base = (BaseTest) result.getInstance();
    	WebDriver driver = base.driver;

        if (driver instanceof TakesScreenshot) {

            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);
            new File("screenshots").mkdirs();

            File destination = new File(
                    "screenshots/" + result.getName() + ".png");

            try {
                Files.copy(source.toPath(), destination.toPath());
                System.out.println("Screenshot captured!");
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}