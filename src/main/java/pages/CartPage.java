package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CartPage extends BasePage {
    public CartPage(WebDriver driver) { super(driver); }

    private By placeOrderBtn = By.xpath("//button[text()='Place Order']");
    private By nameInput = By.id("name");
    private By countryInput = By.id("country");
    private By cityInput = By.id("city");
    private By cardInput = By.id("card");
    private By monthInput = By.id("month");
    private By yearInput = By.id("year");
    private By purchaseBtn = By.xpath("//button[text()='Purchase']");
    private By successHeader = By.xpath("//h2[contains(text(),'Thank you')]");

    public void checkout(String name, String country, String city, String card, String month, String year) {
        driver.findElement(placeOrderBtn).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        driver.findElement(nameInput).sendKeys(name);
        driver.findElement(countryInput).sendKeys(country);
        driver.findElement(cityInput).sendKeys(city);
        driver.findElement(cardInput).sendKeys(card);
        driver.findElement(monthInput).sendKeys(month);
        driver.findElement(yearInput).sendKeys(year);
        driver.findElement(purchaseBtn).click();
    }

    public String getConfirmationMessage() {
        return driver.findElement(successHeader).getText();
    }
}