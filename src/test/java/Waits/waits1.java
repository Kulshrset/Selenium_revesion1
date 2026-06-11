package Waits;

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

public class waits1 {

    @Owner("kk")
    @Severity(SeverityLevel.CRITICAL)
    @Description("testing orange hrm")
    @Test

    public void test_orangehrm() throws InterruptedException{
        WebDriver driver=new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        driver.manage().window().maximize();

        WebElement userinput= driver.findElement(By.xpath("//input[@name='username']"));
        userinput.sendKeys("Admin");


        WebElement password= driver.findElement(By.xpath("//input[@name='password']"));
        password.sendKeys("admin123");

        WebElement btn= driver.findElement(By.xpath("//button[normalize-space()='Login']"));
        btn.click();


       // Thread.sleep(3000);

try{
    Thread.sleep(3000);
} catch (InterruptedException e) {
    throw new RuntimeException(e);
}

        WebElement h6= driver.findElement(By.xpath("//span[@class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']"));
        Assert.assertEquals(h6.getText(),"PIM");

    }








}
