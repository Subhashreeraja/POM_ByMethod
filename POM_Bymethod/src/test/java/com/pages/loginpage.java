package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class loginpage {
	
	WebDriver driver;
	
	        By username=By.xpath("//input[@placeholder='Username']");	
			By password=By.xpath("//input[@placeholder='Password']");
			By titleText=By.xpath("//h5[text()=\"Login\"]");
			By login=By.xpath("//button[@type='submit']");
			
			public loginpage(WebDriver driver) {
				this.driver=driver;
			}
 
			public void setUserName(String strusername) {
				driver.findElement(username).sendKeys(strusername);
			}
			
			public void setPassword(String strpassword) {
				driver.findElement(password).sendKeys(strpassword);
			}
			
			public void clickLogin() {
				driver.findElement(login).click();
			}
			public String getLogintitle() {
				return driver.findElement(titleText).getText();
				
			}
			
			public void login(String strusername,String strpassword) {
				this.setUserName(strusername);
				this.setPassword(strpassword);
				this.clickLogin();
			}
}
