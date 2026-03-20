package com.automation.tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SpecifiedTime {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://www.saucedemo.com/");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
            System.out.println("Application loaded within 5 seconds");
        } catch (Exception e) {
            System.out.println("Application did NOT load within 5 seconds");
        }

        driver.quit();
    }
}