package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterMethod;

public class BaseTest {

    protected WebDriver driver;

    @BeforeMethod
    public void setup() throws InterruptedException {

        driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        Thread.sleep(2000);
    }

    @AfterMethod
    public void tearDown() throws InterruptedException {

        Thread.sleep(2000);

        if (driver != null) {
            driver.quit();
        }
    }
}
