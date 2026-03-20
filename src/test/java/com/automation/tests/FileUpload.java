package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FileUpload {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.get("https://testautomationpractice.blogspot.com/");
driver.manage().window().maximize();
        // Upload file
        driver.findElement(By.id("singleFileInput")).click();

        System.out.println("File uploaded successfully");


    }
}