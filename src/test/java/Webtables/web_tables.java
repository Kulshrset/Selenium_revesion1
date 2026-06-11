package Webtables;

import io.qameta.allure.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class web_tables {

    @Test
    @Description("Testing web tables")
    public void test_webtable() {

        WebDriver driver = new ChromeDriver();
        driver.get("https://vinothqaacademy.com/webtable/");
        driver.manage().window().maximize();

        String firstPart = "//table[@id='myTable']/tbody/tr[";
        String secondPart = "]/td[";
        String thirdPart = "]";

        int rows = driver.findElements(
                By.xpath("//table[@id='myTable']/tbody/tr")
        ).size();

        int columns = driver.findElements(
                By.xpath("//table[@id='myTable']/tbody/tr[1]/td")
        ).size();

        System.out.println("Rows: " + rows);
        System.out.println("Columns: " + columns);

        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= columns; j++) {

                String dynamicXpath =
                        firstPart + i + secondPart + j + thirdPart;

                String data = driver.findElement(By.xpath(dynamicXpath)).getText();

                System.out.println(dynamicXpath);
                System.out.print(data + "\t");
                //String data= driver.findElement(By.xpath(dynamicXpath)).getText();
            }
            System.out.println();
        }

        driver.quit();
    }
}