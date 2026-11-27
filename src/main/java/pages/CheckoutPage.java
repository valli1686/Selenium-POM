package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.WaitUtils;

public class CheckoutPage {

    private final WebDriver driver;

    private final By firstName = By.id("first-name");

    private final By lastName = By.id("last-name");

    private final By postalCode = By.id("postal-code");

    private final By continueButton = By.id("continue");

    private final By finishButton = By.id("finish");

    private final By totalPrice =
        By.className("summary_total_label");

    private final By confirmationMessage =
        By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    public void enterFirstName(String name) {

        WebElement element =
            WaitUtils.waitForVisibility(driver, firstName);

        element.clear();
        element.sendKeys(name);
    }

    public void enterLastName(String name) {

        WebElement element =
            WaitUtils.waitForVisibility(driver, lastName);

        element.clear();
        element.sendKeys(name);
    }

    public void enterPostalCode(String code) {

        WebElement element =
            WaitUtils.waitForVisibility(driver, postalCode);

        element.clear();
        element.sendKeys(code);
    }

    public void enterCustomerDetails(
            String first, String last, String code) {

        enterFirstName(first);
        enterLastName(last);
        enterPostalCode(code);
    }

    public void clickContinue() {

        WaitUtils.waitForClickable(driver, continueButton)
                 .click();

        WaitUtils.waitForUrl(driver, "checkout-step-two.html");
    }

    public String getTotalPrice() {

        return WaitUtils.waitForVisibility(driver, totalPrice)
                        .getText();
    }

    public void clickFinish() {

        WaitUtils.waitForClickable(driver, finishButton)
                 .click();

        WaitUtils.waitForUrl(driver, "checkout-complete.html");
    }

    public String getConfirmationMessage() {

        return WaitUtils.waitForVisibility(
            driver, confirmationMessage
        ).getText();
    }
}