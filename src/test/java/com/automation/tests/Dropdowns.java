package com.automation.tests;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdowns {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();

        driver.get("https://testautomationpractice.blogspot.com/");

        // Create Select object
        Select dropdown = new Select(driver.findElement(By.id("country")));

        // Get all options
        List<WebElement> options = dropdown.getOptions();

        // Print count
        System.out.println("Total options: " + options.size());

        // Print text of each option
        for (WebElement option : options) {
            System.out.println(option.getText());
        }

        driver.quit();
    }
}