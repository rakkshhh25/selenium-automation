package com.automation.tests;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NavigateForwardBackward {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        driver.get("https://www.google.com");
        Thread.sleep(2000);

        driver.navigate().to("https://www.saucedemo.com/");
        Thread.sleep(2000);

        driver.navigate().back();
        Thread.sleep(2000);

      
        driver.navigate().forward();
        Thread.sleep(2000);

        
        driver.navigate().refresh();
        Thread.sleep(2000);

        // 7️⃣ Close browser
        driver.quit();
    }
}