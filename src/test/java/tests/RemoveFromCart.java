package tests;
import pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCart extends BaseTest {

    @Test
    public void verifyRemoveFromCart() throws InterruptedException {

        

    	LoginPage login = new LoginPage(driver);

    	login.enterUsername("standard_user");
    	Thread.sleep(2000);
    	login.enterPassword("secret_sauce");
    	Thread.sleep(2000);
    	login.clickLogin();
    	
    	
        Thread.sleep(2000);
        
    	

        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

        Thread.sleep(2000);
        

        driver.findElement(By.className("shopping_cart_link")).click();

        Thread.sleep(2000);
        

        driver.findElement(By.id("remove-sauce-labs-backpack")).click();

        Thread.sleep(2000);
        

        boolean productRemoved = driver.findElements(
                By.className("cart_item")).isEmpty();

        Assert.assertTrue(productRemoved);

        System.out.println("Product removed successfully!");

        Thread.sleep(2000);

       
    }
}
