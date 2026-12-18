package tests;
import pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginFunctionalityTest extends BaseTest {

    @Test
    public void verifyLogin() throws InterruptedException {

       

    	LoginPage login = new LoginPage(driver);

    	login.enterUsername("standard_user");
    	Thread.sleep(2000);
    	login.enterPassword("secret_sauce");
    	Thread.sleep(2000);
    	login.clickLogin();
    	Thread.sleep(2000);

        String actualUrl = driver.getCurrentUrl();

        Assert.assertTrue(actualUrl.contains("inventory.html"));

        System.out.println("Login Successful!");

        Thread.sleep(3000);

        
    }
}
