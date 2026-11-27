package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;
import utils.WaitUtils;

public class CartPage {

    private final WebDriver driver;

    private final By title = By.className("title");

    private final By cartItems =
        By.className("cart_item");

    private final By productNames =
        By.className("inventory_item_name");

    private final By checkout = By.id("checkout");

    private final By continueShopping =
        By.id("continue-shopping");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return WaitUtils.waitForVisibility(driver, title)
                        .getText();
    }

    public int getItemCount() {
        WaitUtils.waitForVisibility(driver, title);
        return driver.findElements(cartItems).size();
    }

    public void printProductNames() {

        List<WebElement> products =
            driver.findElements(productNames);

        for (WebElement product : products) {
            System.out.println(product.getText());
        }
    }

    public void clickCheckout() {
        WaitUtils.waitForClickable(driver, checkout).click();
        WaitUtils.waitForUrl(driver, "checkout-step-one.html");
    }

    public void continueShopping() {
        WaitUtils.waitForClickable(driver, continueShopping)
                 .click();

        WaitUtils.waitForUrl(driver, "inventory.html");
    }
}