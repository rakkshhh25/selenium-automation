package com.automation.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import java.util.List;
public class DemoCalendarPopup {

	    public static void main(String[] args) {

	        WebDriver driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://testautomationpractice.blogspot.com");

	        // 1️⃣ Open the date picker
	        driver.findElement(By.id("datepicker")).click();

	        // 2️⃣ Select Month
	        Select month = new Select(driver.findElement(By.className("ui-datepicker-month")));
	        month.selectByVisibleText("May");

	        // 3️⃣ Select Year
	        Select year = new Select(driver.findElement(By.className("ui-datepicker-year")));
	        year.selectByVisibleText("1998");

	        // 4️⃣ Select Day
	        List<WebElement> days =
	                driver.findElements(By.xpath("//table[@class='ui-datepicker-calendar']//a"));

	        for (WebElement day : days) {
	            if (day.getText().equals("21")) {
	                day.click();
	                break;
	            }
	        }

	        // driver.quit(); // keep open for verification
	    }
	}