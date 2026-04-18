package Listener;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;

public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        takeScreenshot(result);
    }


    // Easy  method for  snapshots
    private void takeScreenshot(ITestResult result) {

        WebDriver driver = (WebDriver) result.getTestContext().getAttribute("WebDriver");

        if (driver != null) {
            // 2. Take a  photo
            File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

            // 3. Giving  directory  path  where  must  be  saved
            String fileName = "FailureScreenshots/" + result.getName() + ".png";
            File destination = new File(fileName);

            try {
                // creates  folder  if it  is  not  available
                if (!destination.getParentFile().exists()) {
                    destination.getParentFile().mkdirs();
                }

                // 4. Copy the  file by  Java  method
                Files.copy(screenshot.toPath(), destination.toPath(), StandardCopyOption.REPLACE_EXISTING);

                System.out.println("Screenshot saved: " + fileName);
            } catch (IOException e) {
                System.out.println("Failed to save screenshot!");
                e.printStackTrace();
            }
        }
    }
}