package VWO_login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class login {
    @Test
    public void test_app_vwo() throws InterruptedException{

        WebDriver driver=new ChromeDriver();
        driver.get("https://app.vwo.com/#/login");
        driver.manage().window().maximize();
      //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(400));


        //locators

        WebElement input_user_email= driver.findElement(By.id("login-username"));
      input_user_email.sendKeys("admin@gmail.com");
      driver.manage().window().maximize();




      WebElement pass= driver.findElement(By.name("password"));
      pass.sendKeys("horj@345");


      WebElement btn= driver.findElement(By.id("js-login-btn"));
      btn.click();

        ///("5000");

       //Thread.sleep("4000");
//        try {
//            Thread.sleep(4000);
//        } catch (InterruptedException e) {
//            e.printStackTrace();
//        }


        WebElement error_msg=driver.findElement(By.className("notification-box-description"));



        //assertion
        Assert.assertEquals(error_msg.getText(),"Your email, password, IP address or location did not match");





    }





}
