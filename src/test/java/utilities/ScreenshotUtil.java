package utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.*;

import java.io.File;
import java.io.IOException;

public class ScreenshotUtil {

    public static void captureScreenshot(WebDriver driver,
                                         String testName) {

        try {

            if (driver == null) {

                System.out.println("Driver is null. Screenshot skipped.");

                return;
            }

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            File dest = new File(
                    "screenshots/" + testName + ".png");

            FileUtils.copyFile(src, dest);

            System.out.println("Screenshot saved");

        } catch (IOException e) {

            e.printStackTrace();
        }
    }
}