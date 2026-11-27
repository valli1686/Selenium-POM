package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.WaitUtils;

public class ProductsPage {

    private final WebDriver driver;

    private final By title = By.className("title");

    private final By backpack =
        By.id("add-to-cart-sauce-labs-backpack");

    private final By bikeLight =
        By.id("add-to-cart-sauce-labs-bike-light");

    private final By removeBackpack =
        By.id("remove-sauce-labs-backpack");

    private final By removeBikeLight =
        By.id("remove-sauce-labs-bike-light");

    private final By cartCount =
        By.className("shopping_cart_badge");

    private final By cartIcon =
        By.className("shopping_cart_link");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    public String getPageTitle() {
        return WaitUtils.waitForVisibility(driver, title)
                        .getText();
    }

    public void addBackpack() {
        WaitUtils.waitForClickable(driver, backpack).click();
        WaitUtils.waitForVisibility(driver, removeBackpack);
    }

    public void addBikeLight() {
        WaitUtils.waitForClickable(driver, bikeLight).click();
        WaitUtils.waitForVisibility(driver, removeBikeLight);
    }

    public boolean isBackpackAdded() {
        return !driver.findElements(removeBackpack).isEmpty();
    }

    public void removeBackpack() {
        WaitUtils.waitForClickable(driver, removeBackpack)
                 .click();

        WaitUtils.waitForVisibility(driver, backpack);
    }

    public int getCartCount() {

        if (driver.findElements(cartCount).isEmpty()) {
            return 0;
        }

        return Integer.parseInt(
            driver.findElement(cartCount).getText()
        );
    }

    public void openCart() {
        WaitUtils.waitForClickable(driver, cartIcon).click();
        WaitUtils.waitForUrl(driver, "cart.html");
    }
}