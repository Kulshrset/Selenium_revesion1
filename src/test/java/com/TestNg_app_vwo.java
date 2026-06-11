package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class TestNg_app_vwo {

    @Test
    public void test_vwo(){

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://app.vwo.com/#/login");

        Assert.assertEquals(driver.getTitle(),"VWO");
        assertThat(driver.getCurrentUrl()).
                isNotNull().
                isNotBlank().
                isNotEmpty().
                isEqualTo("VWO");
       // driver.close();
        driver.quit();



    }




}
