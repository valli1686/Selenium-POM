package tests;

import base.BaseTest;
import pages.LoginPage;

import utils.ScreenshotUtils;
import utils.WaitUtils;

import org.openqa.selenium.TimeoutException;
import java.io.IOException;

public class LoginTest extends BaseTest {

    public void testLogin()
            throws InterruptedException, IOException {

        try {

            setup();

            LoginPage login = new LoginPage(driver);

            login.login("standard_user", "secret_sauce");

            // Wait for successful navigation
            WaitUtils.waitForUrl(driver, "inventory.html");

            Thread.sleep(3000);

            System.out.println("Login: PASS");

            ScreenshotUtils.captureScreenshot(
                driver, "LoginSuccess"
            );

        } catch (TimeoutException e) {

            System.out.println("Login: FAIL");

            if (driver != null) {
                ScreenshotUtils.captureScreenshot(
                    driver, "LoginFailure"
                );
            }

        } finally {

            tearDown();
        }
    }

    public static void main(String[] args)
            throws InterruptedException, IOException {

        LoginTest test = new LoginTest();

        test.testLogin();
    }
}