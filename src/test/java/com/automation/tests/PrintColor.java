package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class PrintColor {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();

        driver.get("https://www.saucedemo.com/");
        driver.manage().window().maximize();
       String color=driver.findElement(By.id("login-button")).getCssValue("color");
System.out.println(color);

	}

}
