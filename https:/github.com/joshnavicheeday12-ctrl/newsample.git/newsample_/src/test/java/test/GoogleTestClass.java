package test;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import pages.googlesearchpage;

public class GoogleTestClass {
	static WebDriver driver;
	public static void main(String[] args)  {
		googleSearch();
		driver.quit();
	}
	
	public static void googleSearch() {
		
		driver = new EdgeDriver();
		driver.get("https://www.google.com");
		driver.manage().window().maximize();
		
		googlesearchpage.textbox_search(driver).sendKeys("India");
		googlesearchpage.textbox_search(driver).sendKeys(Keys.ENTER);
		
	}

}


