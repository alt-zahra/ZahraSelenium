package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) { super(driver); }

    private By userInput = By.id("loginusername");
    private By passInput = By.id("loginpassword");
    private By loginBtn = By.xpath("//button[text()='Log in']");

    public void login(String user, String pass) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(userInput));
        driver.findElement(userInput).sendKeys(user);
        driver.findElement(passInput).sendKeys(pass);
        driver.findElement(loginBtn).click();
    }
}