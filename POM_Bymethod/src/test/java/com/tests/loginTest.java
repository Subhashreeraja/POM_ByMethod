package com.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.pages.loginpage;

public class loginTest extends baseTest{
  @Test(priority=0)
  public void loginTest() {
	  objLogin=new loginpage(driver);
	  
	  String loginPageTitle=objLogin.getLogintitle();
	  Assert.assertTrue(loginPageTitle.contains("Login"));
  }
}
