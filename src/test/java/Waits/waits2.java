package Waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class waits2 {
    public static void main(String[] args) {

        ChromeDriver driver=new ChromeDriver();
       // driver.manage().window().maximize();

      //  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));


        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
        driver.get("https://app.vwo.com");

       //   Wait.until(ExpectedConditions.visibilityOfElementLocated(By.className("notification-box-description")));




    }

}
