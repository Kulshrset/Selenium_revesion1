package com;

import org.openqa.selenium.chrome.ChromeDriver;

public class xpaths {
    public static void main(String[] args){
        ChromeDriver driver =new ChromeDriver();

        driver.get("https://www.youtube.com/watch?v=wnlfD625Eqo");
        driver.manage().window().maximize();

        driver.close();




    }
}
