package Srikanth_Package;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RightClick {
	
	WebDriver driver;

	public static void main(String[] args) {
		
		RightClick obj = new RightClick();
		obj.ggg();
		// TODO Auto-generated method stub

	}
	
	public void ggg()
	{
		driver = new ChromeDriver();
		driver.get("https://www.google.com");
		driver.findElement(By.xpath("\"//span[text()='right click me']\""));
	}
	

}
