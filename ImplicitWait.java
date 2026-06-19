package com.WaitsDemo.Test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ImplicitWait {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.easemytrip.com/");
		driver.findElement(By.id("rtrip")).click();
		driver.findElement(By.id("FromSector_show")).sendKeys("Delhi", Keys.ENTER);
		driver.findElement(By.id("Editbox13_show")).sendKeys("Mumbai", Keys.ENTER);
		driver.findElement(By.id("ddate")).click();
		driver.findElement(By.id("trd_0_14/06/2026")).click();
		driver.findElement(By.id("rdate")).click();
		driver.findElement(By.id("trd_3_17/06/2026")).click();
		
		driver.findElement(By.className("srchBtnSe")).click();

	}

}
