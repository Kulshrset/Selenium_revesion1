package com;

import io.qameta.allure.Description;
import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Xpaths2 {



//
//    Username : Admin
//    Password : admin123

@Owner("kk")
    @Severity(SeverityLevel.CRITICAL)
    @Description("login in orange hrm")
    @Test

    public void test_orange_hrm() throws InterruptedException {
    WebDriver driver=new ChromeDriver();
    driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

   //hread.sleep();
    Thread.sleep(4000);
    WebElement input_name= driver.findElement(By.xpath("//input[@name='username']"));
    input_name.sendKeys("Admin");

    WebElement pass= driver.findElement(By.xpath("//input[@name=\"password\"]"));
    pass.sendKeys(" admin123");

    Thread.sleep(4000);

    WebElement but=driver.findElement(By.xpath("//button[@type='submit']"));
    but.click();

    Thread.sleep(4000);


    WebElement h6= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));
    Assert.assertEquals(h6.getText(),"PIM");



driver.quit();























}

}
