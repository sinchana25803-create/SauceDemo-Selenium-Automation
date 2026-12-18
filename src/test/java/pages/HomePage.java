package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    By cartIcon = By.className("shopping_cart_link");
    By menuButton = By.id("react-burger-menu-btn");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickCart() {
        driver.findElement(cartIcon).click();
    }

    public void clickMenu() {
        driver.findElement(menuButton).click();
    }
}