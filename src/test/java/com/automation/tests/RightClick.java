package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class RightClick {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/#");

        Actions act = new Actions(driver);

        act.contextClick(driver.findElement(By.id("rightClickBtn")))
           .perform();

        System.out.println("Right click performed");
        driver.quit();
    }
}