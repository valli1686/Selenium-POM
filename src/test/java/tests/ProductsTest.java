package tests;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;

import utils.WaitUtils;
import utils.ScreenshotUtils;

import java.io.IOException;

public class ProductsTest extends BaseTest {

    public void testProducts()
            throws InterruptedException, IOException {

        try {

            setup();

            LoginPage login = new LoginPage(driver);

            login.login("standard_user", "secret_sauce");

            WaitUtils.waitForUrl(driver, "inventory.html");

            ProductsPage products = new ProductsPage(driver);

            if (!products.getPageTitle().equals("Products")) {
                throw new IllegalStateException(
                    "Products page not displayed"
                );
            }

            System.out.println("Products page: PASS");

            // Add backpack
            products.addBackpack();

            Thread.sleep(3000);

            // Add bike light
            products.addBikeLight();

            Thread.sleep(3000);

            // Verify cart count
            if (products.getCartCount() != 2) {
                throw new IllegalStateException(
                    "Expected 2 products in cart"
                );
            }

            System.out.println("Add products: PASS");

            ScreenshotUtils.captureScreenshot(
                driver, "AddProductsSuccess"
            );

            // Remove backpack
            products.removeBackpack();

            Thread.sleep(3000);

            if (products.getCartCount() != 1) {
                throw new IllegalStateException(
                    "Expected 1 product in cart"
                );
            }

            System.out.println("Remove product: PASS");

            ScreenshotUtils.captureScreenshot(
                driver, "RemoveProductSuccess"
            );

            // Open shopping cart
            products.openCart();

            Thread.sleep(3000);

            System.out.println("Cart opened: PASS");

        } catch (RuntimeException e) {

            System.out.println("Products test: FAIL");
            System.out.println(e.getMessage());

            if (driver != null) {
                try {
                    ScreenshotUtils.captureScreenshot(
                        driver, "ProductsFailure"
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

        ProductsTest test = new ProductsTest();
        test.testProducts();
    }
}