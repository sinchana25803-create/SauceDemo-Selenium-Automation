package tests;
import pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCart extends BaseTest{

    @Test
    public void verifyAddToCart() throws InterruptedException {

       
    	LoginPage login = new LoginPage(driver);

    	login.enterUsername("standard_user");
    	Thread.sleep(2000);
    	login.enterPassword("secret_sauce");
    	Thread.sleep(2000);
    	login.clickLogin();

        Thread.sleep(2000);

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        Thread.sleep(2000);

        String cartCount = driver.findElement(By.className("shopping_cart_badge")).getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("Product added to cart successfully!");

        Thread.sleep(2000);

        
    }
}