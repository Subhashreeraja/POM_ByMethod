package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.dashboardpage;
import com.pages.loginpage;

public class dashboardTest extends baseTest {
  @Test
  public void  dashboardTest () {
	  objLogin=new loginpage(driver);
	  
	  objLogin.login("Admin", "admin123");
	  objDashboardPage=new dashboardpage(driver);
	  
	  String dashboardPageTitle=objDashboardPage.getHomePageText();
	  Assert.assertTrue(dashboardPageTitle.contains("Dashboard"));
	 
  }
}
