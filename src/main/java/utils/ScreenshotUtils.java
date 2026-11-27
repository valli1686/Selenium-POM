package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

public class ScreenshotUtils {

    public static void captureScreenshot(
            WebDriver driver, String fileName)
            throws IOException {

        // Create screenshots folder
        Files.createDirectories(Paths.get("screenshots"));

        // Capture screenshot
        TakesScreenshot ts = (TakesScreenshot) driver;

        File source = ts.getScreenshotAs(OutputType.FILE);

        // Destination
        File destination =
            new File("screenshots/" + fileName + ".png");

        // Save screenshot
        Files.copy(source.toPath(), destination.toPath(),
                StandardCopyOption.REPLACE_EXISTING);

        System.out.println("Screenshot saved: " +
                destination.getAbsolutePath());
    }
}