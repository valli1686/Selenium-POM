package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class WaitUtils {

    // Visibility using By locator
    public static WebElement waitForVisibility(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Visibility using WebElement
    public static WebElement waitForVisibility(
            WebDriver driver, WebElement element) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.visibilityOf(element)
        );
    }

    // Clickable using By locator
    public static WebElement waitForClickable(
            WebDriver driver, By locator) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Clickable using WebElement
    public static WebElement waitForClickable(
            WebDriver driver, WebElement element) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.elementToBeClickable(element)
        );
    }

    // URL verification
    public static boolean waitForUrl(
            WebDriver driver, String text) {

        WebDriverWait wait = new WebDriverWait(
            driver, Duration.ofSeconds(10)
        );

        return wait.until(
            ExpectedConditions.urlContains(text)
        );
    }
}