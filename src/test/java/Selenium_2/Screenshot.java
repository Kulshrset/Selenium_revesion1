package Selenium_2;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import java.io.File;

public class Screenshot {

    @Owner("kk")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Testing screenshot functionality")
    @Test
    public void test_screenshot() throws Exception {

        WebDriver driver = new ChromeDriver();

       // driver.get("https://opensource-demo.orangehrmlive.com/");
        driver.get("https://www.magnific.com/photos/sea");

        TakesScreenshot ts = (TakesScreenshot) driver;
        File src = ts.getScreenshotAs(OutputType.FILE);

        FileHandler.copy(src, new File("screenshot.png"));

        driver.quit();
    }
}