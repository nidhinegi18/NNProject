package Selenium;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Sel1{

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//System.setProperty("webdriver.chrome.driver", "C:/Nidhi Projects/chromedriver-win64/chromedriver");
ChromeDriver driver=new ChromeDriver();
driver.get("https://rahulshettyacademy.com/AutomationPractice/");
System.out.println(driver.getTitle());
System.out.println(driver.getCurrentUrl());

//driver.close();
driver.quit();
	}

}
