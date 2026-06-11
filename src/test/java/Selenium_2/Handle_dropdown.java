package Selenium_2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class Handle_dropdown {

    @Test
    public void test_dropdown() {

        WebDriver driver = new ChromeDriver();

        driver.get("https://the-internet.herokuapp.com/dropdown");
        driver.manage().window().maximize();

        Select select = new Select(driver.findElement(By.id("dropdown")));

        select.selectByVisibleText("Option 1");

        driver.quit();
    }
}
