package basic;

import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class WindowHandling {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new EdgeDriver();
		
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
		
		String mainWindow = driver.getWindowHandle();
		
		driver.switchTo().newWindow(org.openqa.selenium.WindowType.TAB);
		driver.get("https://www.bing.com");
		
		Set<String>allWindows = driver.getWindowHandles();
		System.out.println("Total windows opened:" + allWindows.size());
		
		driver.switchTo().window(mainWindow);
		driver.close();
		
		for(String window:allWindows) {
			if(!window.equals(mainWindow)) {
				driver.switchTo().window(window);
			}
		}
		
		System.out.println("Windows after closing main window:" + driver.getWindowHandles().size());
		Thread.sleep(30000);
		driver.quit();
	}

}
