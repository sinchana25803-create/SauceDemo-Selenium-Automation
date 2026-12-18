package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void verifyInvalidLogin() throws InterruptedException{

       
        driver.findElement(By.id("user-name")).sendKeys("wrong_user");
        Thread.sleep(2000);
        driver.findElement(By.id("password")).sendKeys("wrong_password");
        Thread.sleep(2000);

        driver.findElement(By.id("login-button")).click();
        Thread.sleep(2000);

        String errorMessage = driver.findElement(
                By.cssSelector("[data-test='error']")).getText();

        Assert.assertTrue(errorMessage.contains("Username and password do not match"));

        System.out.println("Invalid login validation successful!");
        Thread.sleep(2000);

       
    }
}
