package com.tests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.pages.dashboardpage;
import com.pages.loginpage;

public class baseTest {
  public static WebDriver driver;
  loginpage objLogin;
  dashboardpage objDashboardPage;
  
  @BeforeClass
  public void setup() {
	  ChromeOptions options = new ChromeOptions();
      options.addArguments("--remote-allow-origins=*");
      driver = new ChromeDriver(options);
      
	  driver=new ChromeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	  driver.get("https://opensource-demo.orangehrmlive.com/");
  }
  
  @AfterClass
  public void close() {
	  driver.close();
  }
  
}
