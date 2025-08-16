// Place this file in your "Stepdefinitions" package

package Stepdefinitions;

import Baseclass.libarrayclass; // Import your base class
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    // This method will run after every single scenario
    @After
    public void tearDown(Scenario scenario) {
        // Check if the scenario failed
        if (scenario.isFailed()) {
            // Take a screenshot if the test fails
            try {
                // Assuming your WebDriver instance in libarrayclass is static and named 'driver'
                final byte[] screenshot = ((TakesScreenshot) libarrayclass.driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", "screenshot");
            } catch (Exception e) {
                System.out.println("Failed to take screenshot: " + e.getMessage());
            }
        }

        // This is the most important part: ensure the browser is always closed!
        try {
            if (libarrayclass.driver != null) {
                libarrayclass.driver.quit();
            }
        } catch (Exception e) {
            System.out.println("Error while quitting the driver: " + e.getMessage());
        }
    }
}