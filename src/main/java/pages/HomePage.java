package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class HomePage extends BasePage {
    public HomePage(WebDriver driver) { super(driver); }

    private By loginMenu = By.id("login2");
    private By userLabel = By.id("nameofuser");
    private By cartMenu = By.id("cartur");

    public void clickLogin() { driver.findElement(loginMenu).click(); }

    public String getUserLoggedIn() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userLabel));
        return driver.findElement(userLabel).getText();
    }

    public void clickProduct(String productName) {
        driver.findElement(By.linkText(productName)).click();
    }

    public void goToCart() { driver.findElement(cartMenu).click(); }
}