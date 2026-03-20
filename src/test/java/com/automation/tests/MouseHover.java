package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
        Actions act = new Actions(driver);
        act.moveToElement(driver.findElement(By.xpath("//button[@class='dropbtn']"))).perform();
        System.out.println("Mouse hover performed");
        driver.quit();
    }
}