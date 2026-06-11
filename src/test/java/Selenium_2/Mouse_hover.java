package Selenium_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class Mouse_hover {

    @Test
    public void test_mouse_hover() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://demoqa.com/menu");
        driver.manage().window().maximize();

        WebElement menu = driver.findElement(By.linkText("Main Item 2"));

        Actions act = new Actions(driver);

        act.moveToElement(menu).perform();

        System.out.println("Mouse Hover Performed");

        driver.quit();
    }
}