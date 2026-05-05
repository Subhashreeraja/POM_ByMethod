package com.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class dashboardpage {
	WebDriver driver;
	By dashboardPageTitle=By.cssSelector(".oxd-text.oxd-text--h6.oxd-topbar-header-breadcrumb-module");
	
	public dashboardpage(WebDriver driver) {
		this.driver=driver;
	}
	
	public String getHomePageText() {
		return driver.findElement( dashboardPageTitle).getText();
	}

}
