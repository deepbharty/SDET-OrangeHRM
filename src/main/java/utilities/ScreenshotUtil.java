package utilities;

import factory.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.nio.file.Files;

public class ScreenshotUtil {

    public static String takeScreenshot(String testName, String status) {
        try {
            WebDriver driver = DriverFactory.getDriver();

            File src = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Screenshot folder inside Extent report
            String screenshotDir = "target/ExtentReport/screenshots/";

            File dest = new File(
                    screenshotDir + testName + "_" + status + ".png"
            );

            dest.getParentFile().mkdirs();
            Files.copy(src.toPath(), dest.toPath());

            return dest.getPath();   // important for Extent attachment

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
