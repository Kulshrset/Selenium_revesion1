package com;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumcmd {
    public static void main(String[] args) {

        WebDriver driver=new ChromeDriver();

        driver.get("https://www.browserstack.com/dg/browserstack-vs-katalon-dg?utm_source=google&utm_medium=cpc&utm_platform=paidads&utm_content=809024576398&utm_campaign=Search-Competitor-Katalon-Global-Navigational&utm_campaigncode=Katalon-Core+9302026&utm_term=e+katalon&gad_source=1&gad_campaignid=21415430814&gbraid=0AAAAADD4yG0R4s3hyhPj8EivoM_6p1rWr&gclid=Cj0KCQjwof_QBhCgARIsADaMzOcbWFCMHmo21buPDibYHbKQu87iOWS6lH_r5tpKH6_DVMbL6VGeBpkaAgD4EALw_wcB");
        driver.manage().window().maximize();
        System.out.println(driver.getTitle());
        System.out.println(driver.getCurrentUrl());
        System.out.println(driver.getPageSource());

        driver.quit();


    }
}
