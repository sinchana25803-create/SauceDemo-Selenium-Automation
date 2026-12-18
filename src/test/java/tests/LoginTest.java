package tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{

    @Test
    public void openWebsite() throws InterruptedException
    {

       
        System.out.println("Website Title: " + driver.getTitle());
        Thread.sleep(5000);

        
    }
}