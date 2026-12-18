package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyPageTitle() throws InterruptedException {

       

        String actualTitle = driver.getTitle();

        System.out.println("Actual Title: " + actualTitle);

        Assert.assertEquals(actualTitle, "Swag Labs");

        Thread.sleep(3000);

        
    }
}