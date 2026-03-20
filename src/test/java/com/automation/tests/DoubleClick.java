package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DoubleClick {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        Actions act = new Actions(driver);

        act.doubleClick(driver.findElement(By.xpath("//button[@ondblclick='myFunction1()']")))
           .perform();

        System.out.println("Double click performed");
    }
}