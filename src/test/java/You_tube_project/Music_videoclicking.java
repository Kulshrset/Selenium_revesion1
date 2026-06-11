package You_tube_project;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class Music_videoclicking {

    @Test
    public void playNextSong() throws Exception {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

       // driver.get("https://www.youtube.com/watch?v=nDjloeIB3Pc");
        driver.get("https://www.youtube.com/watch?v=nDjloeIB3Pc");




        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait until the video player is loaded
//        wait.until(ExpectedConditions.visibilityOfElementLocated(
//                By.cssSelector(".html5-video-player")));

        String firstTitle = driver.getTitle();
        System.out.println("First Song: " + firstTitle);

        // Let the song play for 10 seconds
        Thread.sleep(10000);

        // Wait for Next button and click it
//        WebElement nextButton = wait.until(
//                ExpectedConditions.elementToBeClickable(
//                        By.cssSelector(".ytp-next-button")));
//
//        nextButton.click();
//
//        // Wait until title changes
//        wait.until(ExpectedConditions.not(
//                ExpectedConditions.titleIs(firstTitle)));
//
//        String secondTitle = driver.getTitle();
//        System.out.println("Second Song: " + secondTitle);
//
//        Thread.sleep(5000);
//
//        driver.quit();


        // Move mouse to video to show controls
        WebElement player =
                driver.findElement(By.cssSelector(".html5-video-player"));

        Actions actions = new Actions(driver);
        actions.moveToElement(player).perform();

// Click Next using JavaScript
        WebElement nextButton =
                driver.findElement(By.cssSelector(".ytp-next-button"));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].click();", nextButton);

// Wait for title change
        wait.until(ExpectedConditions.not(
                ExpectedConditions.titleIs(firstTitle)));

        System.out.println("Second Song: " + driver.getTitle());

        driver.quit();



    }
}