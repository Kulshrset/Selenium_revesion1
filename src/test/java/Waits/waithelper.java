package Waits;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

public class waithelper {

    public static void waitJVM(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }


    public static void implicitwait(WebDriver driver, int time) {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
    }

    public static void checkVisibility(WebDriver driver, By locator, int time) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(time));
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

//    public static void checkVisibility(WebDriver driver, By loctor) {
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)) {
//            wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
//
//        }


    }
    //public static void checkVisibilityOfAndTextToBePresentElement(WebDriver driver, WebElement element){
//        WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(3));
//        wait.until(ExpectedConditions.visibilityOf(element));
//        wait.until(ExpectedConditions.textToBePresentInElement(element,"Your email,password, IP address or location did not match"));
//}



