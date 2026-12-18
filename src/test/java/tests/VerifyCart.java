package tests;
import pages.LoginPage;
import pages.HomePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class VerifyCart extends BaseTest {

    @Test
    public void verifyCartProduct() throws InterruptedException {

     
        
    	LoginPage login = new LoginPage(driver);

    	login.enterUsername("standard_user");
    	Thread.sleep(2000);
    	login.enterPassword("secret_sauce");
    	Thread.sleep(2000);
    	login.clickLogin();

        Thread.sleep(2000);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        Thread.sleep(2000);

        HomePage home = new HomePage(driver);
        home.clickCart();

        Thread.sleep(2000);

        String productName = driver.findElement(
                By.className("inventory_item_name")).getText();

        Assert.assertEquals(productName, "Sauce Labs Backpack");

        System.out.println("Cart product verified successfully!");

        Thread.sleep(2000);

        
    }
}