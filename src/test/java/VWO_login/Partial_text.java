package VWO_login;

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

public class Partial_text {


    @Owner("nishu")
    @Severity(SeverityLevel.BLOCKER)
    @Description("verify strat trial ")
    @Test

    public void test_partialy() throws InterruptedException {
        WebDriver driver=new ChromeDriver();
        driver.get("https://app.vwo.com/#/login");

//https://vwo.com/free-trial/?utm_medium=website&utm_source=login-page&utm_campaign=mof_eg_loginpage

        //gohax24276@dosbee.com

        WebElement start_partial_match= driver.findElement(By.partialLinkText("Start a free trial"));
        start_partial_match.click();
        Thread.sleep(4000);

        Assert.assertTrue(driver.getCurrentUrl().contains("free_trial"));


        WebElement free= driver.findElement(By.id("page-v1-step1-email"));
        free.sendKeys("gohax24276@dosbee.com");

WebElement checkbox_pilicy= driver.findElement(By.name("gdpr_consent_checkbox"));
checkbox_pilicy.click();

WebElement button= driver.findElement(By.tagName("button"));
button.click();


WebElement error_msg= driver.findElement(By.className("invalid-reason"));
Assert.assertEquals(error_msg.getText(),"The email address you entered is incorrect.");

    }
}
