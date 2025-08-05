package com.hclTech.login;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Eg2 {
	static WebDriver driver;

	
	@BeforeSuite
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\gowri.sankerp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();
		
	}
	
	@Test
	public void launchBrowser1() {
		driver.get("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
	}
	
	@Test(dependsOnMethods = "launchBrowser1")
	public void leftClick() {

		Actions a = new Actions(driver);
		a.click(driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[1]"))).perform();
	}
	
	@Test(dependsOnMethods = "leftClick")
	public void doubleClick() {

		Actions a = new Actions(driver);
		a.doubleClick(driver.findElement(By.xpath("/html/body/main/div/div/div[2]/button[3]"))).perform();//double Click
	}
	
	@Test(dependsOnMethods = "doubleClick")
	public void browserClose() {
		driver.close();
	}

	
}
