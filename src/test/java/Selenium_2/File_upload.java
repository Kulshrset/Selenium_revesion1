package Selenium_2;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class File_upload {


    @Owner("nishu")
    @Severity(SeverityLevel.CRITICAL)
    @Description("file upload")
    @Test

    public  void test_FU(){

       // ChromeDriver driver=new ChromeDriver();
         WebDriver driver=new ChromeDriver();
         driver.get("https://the-internet.herokuapp.com/upload");
driver.manage().window().maximize();



//        driver.findElement(By.id("file-upload"))
//                .sendKeys(C:\\Users\\Kulshrest Parjapati\\Downloads\\resume important (1.1).pdf");

        driver.findElement(By.id("file-upload"))
                .sendKeys("C:\\Users\\Kulshrest Parjapati\\Downloads\\resume important (1.1).pdf");

        driver.findElement(By.id("file-submit")).click();
        System.out.println("file upload successfully");


driver.quit();

    }






}
