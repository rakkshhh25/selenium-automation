package com.automation.tests;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class AlertPopupText {

	public static void main(String[] args) {

		        WebDriver driver = new ChromeDriver();
		        driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		        driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

		        Alert alert = driver.switchTo().alert();

		        String alertText = alert.getText();
		        System.out.println("Alert text: " + alertText);
		        if (alertText.equals("I am a JS Alert")) {
		            System.out.println("Alert text verification PASSED");
		        } else {
		            System.out.println("Alert text verification FAILED");
		        }

		        alert.accept();
		        driver.close();
	}

}
