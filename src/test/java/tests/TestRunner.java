package tests;

public class TestRunner {

    public static void main(String[] args) {

        int passed = 0;
        int failed = 0;

        // Login Test
        try {

            System.out.println("\n--- LOGIN TEST ---");

            LoginTest login = new LoginTest();
            login.testLogin();

            passed++;

        } catch (Exception e) {

            failed++;
            System.out.println("Login Test Failed: "
                    + e.getMessage());
        }

        // Products Test
        try {

            System.out.println("\n--- PRODUCTS TEST ---");

            ProductsTest products = new ProductsTest();
            products.testProducts();

            passed++;

        } catch (Exception e) {

            failed++;
            System.out.println("Products Test Failed: "
                    + e.getMessage());
        }

        // Checkout Test
        try {

            System.out.println("\n--- CHECKOUT TEST ---");

            CheckoutTest checkout = new CheckoutTest();
            checkout.testCheckout();

            passed++;

        } catch (Exception e) {

            failed++;
            System.out.println("Checkout Test Failed: "
                    + e.getMessage());
        }

        // Final Report
        System.out.println("\n--- TEST SUMMARY ---");

        System.out.println("Total Tests: " + (passed + failed));
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}