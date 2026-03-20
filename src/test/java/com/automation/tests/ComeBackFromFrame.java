package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ComeBackFromFrame {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/iframe");

        driver.switchTo().frame(0);
       
        driver.findElement(By.id("tinymce")).sendKeys("Inside frame");
        // Come back to main page
        driver.switchTo().defaultContent();

        driver.findElement(By.linkText("Elemental Selenium")).click();

    }
}