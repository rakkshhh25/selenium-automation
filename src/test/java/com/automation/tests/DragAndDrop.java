package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");

        Actions act = new Actions(driver);

        act.dragAndDrop(
                driver.findElement(By.id("draggable")),
                driver.findElement(By.id("droppable"))
        ).perform();

        System.out.println("Drag and drop completed");
    }
}