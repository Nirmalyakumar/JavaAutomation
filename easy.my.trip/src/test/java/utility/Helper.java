package utility;

import java.io.File;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Helper 
{
    public static void capturedScreenShot(WebDriver driver)
    {
        try
        {
            TakesScreenshot ts = (TakesScreenshot) driver;

            File source = ts.getScreenshotAs(OutputType.FILE);

            FileUtils.copyFile(source,
                    new File("./ScreenShots/saucelabs_" + getCurrentDateTime() + ".png"));

            System.out.println("Screenshot Captured");
        }
        catch (Exception e)
        {
            System.err.println("Screenshot failed: " + e.getMessage());
        }
    }

    public static String getCurrentDateTime()
    {
        return LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("MM_dd_yyyy_HH_mm_ss"));
    }
}