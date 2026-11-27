package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;

    // WebElements
    @FindBy(id = "user-name")
    private WebElement username;

    @FindBy(id = "password")
    private WebElement password;

    @FindBy(id = "login-button")
    private WebElement loginButton;

    @FindBy(css = "[data-test='error']")
    private WebElement errorMessage;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String name) {

        WaitUtils.waitForVisibility(driver, username)
                 .clear();

        username.sendKeys(name);
    }

    public void enterPassword(String pass) {

        WaitUtils.waitForVisibility(driver, password)
                 .clear();

        password.sendKeys(pass);
    }

    public void clickLogin() {

        WaitUtils.waitForClickable(driver, loginButton)
                 .click();
    }

    public void login(String name, String pass) {

        enterUsername(name);
        enterPassword(pass);
        clickLogin();
    }

    public String getErrorMessage() {

        return WaitUtils.waitForVisibility(
            driver, errorMessage
        ).getText();
    }
}