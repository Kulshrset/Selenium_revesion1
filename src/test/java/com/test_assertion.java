package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

public class test_assertion {



    @Test
    public void test_ng(){

        WebDriver driver=new ChromeDriver();
        driver.manage().window().maximize();

          driver.get("https://google.com");


         //TestNg

       //
        //Assert.assertEquals(driver.getCurrentUrl(),"https://www.google.com");

       Assert.assertEquals(driver.getTitle(),"Google");

       assertThat(driver.getCurrentUrl())
               .isNotBlank()
               .isNotEmpty()
               .isNotNull()
               .isEqualTo("Google");


        driver.quit();



    }
}
