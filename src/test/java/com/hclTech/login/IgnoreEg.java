package com.hclTech.login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class IgnoreEg {

	WebDriver driver;
	@BeforeSuite(groups = {"smoketest"})
	public void launchBrowser() {
		System.setProperty("webdriver.chrome.driver", "C:\\Users\\gowri.sankerp\\Downloads\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		driver = new ChromeDriver();

	}
	
	@Test(groups = {"smoketest"})
	public void username1() {	

		driver.get("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		System.out.print(1);
	}
	@Test
	public void username2() {	

		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		System.out.print(2);

	
	}
	@Test

	public void username3() {	

		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		driver.navigate().to("https://www.bing.com/search?qs=HS&pq=implicit+wait+in+testng&sk=CSYN1&sc=12-23&pglt=2083&q=implicit+wait+in+testng&cvid=352d2c30c540443e89cb00cb2556fbb4&gs_lcrp=EgRlZGdlKgYIARAAGEAyBggAEEUYOzIGCAEQABhAMgYIAhAAGEAyBggDEAAYQDIGCAQQABhAMgYIBRAAGEAyBggGEAAYQDIGCAcQABhAMgYICBAAGEAyCAgJEOkHGPxV0gEINTgyMmowajGoAgCwAgA&FORM=ANNAB1&PC=U531");
		driver.manage().window().maximize();
		System.out.print(3);

	}
	@Test(groups = {"smoketest"})
public void username4() {	

		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		System.out.print(4);

		
	}
	@Test
public void username5() {	

		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		System.out.print(5);

	}	@Test
public void username6() {	

		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		System.out.print(6);

	}	@Test
public void username7() {	

		driver.navigate().to("https://www.tutorialspoint.com/selenium/practice/buttons.php");
		driver.manage().window().maximize();
		System.out.print(7);

	}
}
