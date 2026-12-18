package tests;
import pages.LoginPage;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest extends BaseTest {

    @Test
    public void verifyLogout() throws InterruptedException {


    	LoginPage login = new LoginPage(driver);

    	login.enterUsername("standard_user");
    	Thread.sleep(2000);
    	login.enterPassword("secret_sauce");
    	Thread.sleep(2000);
    	login.clickLogin();

        Thread.sleep(2000);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement menu = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("react-burger-menu-btn"))
        );
        menu.click();

        WebElement logout = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("logout_sidebar_link"))
        );

        wait.until(ExpectedConditions.elementToBeClickable(logout)).click();

        boolean loginButtonDisplayed = wait.until(
            ExpectedConditions.visibilityOfElementLocated(By.id("login-button"))
        ).isDisplayed();

        Assert.assertTrue(loginButtonDisplayed);

        System.out.println("Logout successful!");

       
    }
}
