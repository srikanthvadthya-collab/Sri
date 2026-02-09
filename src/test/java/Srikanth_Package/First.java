package Srikanth_Package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class First {

	WebDriver Driver;
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		First obj = new First();
		obj.F1();
		

	}
	public void F1()
	{
		Driver=new ChromeDriver();
		Driver.get("https://google.com");
	}

}
