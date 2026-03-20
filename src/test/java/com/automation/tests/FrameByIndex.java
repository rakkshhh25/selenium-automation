package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameByIndex {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://the-internet.herokuapp.com/iframe");

        // Locate frame element
        WebElement frame = driver.findElement(By.id("mce_0_ifr"));

        // Switch to frame
        driver.switchTo().frame(frame);

        driver.findElement(By.id("tinymce")).sendKeys("Frame by WebElement");

        driver.quit();
    }
}