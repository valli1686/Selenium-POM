package tests;

import base.BaseTest;

import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;
import pages.CheckoutPage;

import utils.WaitUtils;
import utils.ScreenshotUtils;

import java.io.IOException;

public class CheckoutTest extends BaseTest {

    public void testCheckout()
            throws InterruptedException, IOException {

        try {

            setup();

            // 1. Login
            LoginPage login = new LoginPage(driver);

            login.login("standard_user", "secret_sauce");

            WaitUtils.waitForUrl(driver, "inventory.html");

            System.out.println("Login: PASS");

            // 2. Products page
            ProductsPage products = new ProductsPage(driver);

            products.addBackpack();

            Thread.sleep(3000);

            products.addBikeLight();

            Thread.sleep(3000);

            if (products.getCartCount() != 2) {
                throw new IllegalStateException(
                    "Expected 2 products in cart"
                );
            }

            System.out.println("Add products: PASS");

            products.openCart();

            // 3. Cart page
            CartPage cart = new CartPage(driver);

            if (!cart.getPageTitle().equals("Your Cart")
                    || cart.getItemCount() != 2) {

                throw new IllegalStateException(
                    "Cart verification failed"
                );
            }

            System.out.println("Cart verification: PASS");

            System.out.println("Products in cart:");

            cart.printProductNames();

            ScreenshotUtils.captureScreenshot(
                driver, "CartSuccess"
            );

            cart.clickCheckout();

            Thread.sleep(3000);

            // 4. Checkout page
            CheckoutPage checkout = new CheckoutPage(driver);

            checkout.enterCustomerDetails(
                "Test", "User", "533101"
            );

            Thread.sleep(3000);

            checkout.clickContinue();

            System.out.println(checkout.getTotalPrice());

            Thread.sleep(3000);

            checkout.clickFinish();

            // 5. Order verification
            String message =
                checkout.getConfirmationMessage();

            if (!message.equals("Thank you for your order!")) {
                throw new IllegalStateException(
                    "Order confirmation failed"
                );
            }

            System.out.println(message);
            System.out.println("Order placement: PASS");

            ScreenshotUtils.captureScreenshot(
                driver, "OrderSuccess"
            );

            Thread.sleep(3000);

        } catch (RuntimeException e) {

            System.out.println("Checkout test: FAIL");
            System.out.println(e.getMessage());

            if (driver != null) {
                try {
                    ScreenshotUtils.captureScreenshot(
                        driver, "CheckoutFailure"
                    );
                } catch (Exception screenshotError) {
                    e.addSuppressed(screenshotError);
                }
            }

            throw e;

        } finally {
            tearDown();
        }
    }

    public static void main(String[] args)
            throws InterruptedException, IOException {

        CheckoutTest test = new CheckoutTest();
        test.testCheckout();
    }
}