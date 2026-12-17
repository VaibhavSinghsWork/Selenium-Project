package com.sauce.tests;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest{
	@Test(priority=1)
	public void verifyTitle() {
		String title=driver.getTitle();
		
		System.out.println("Title is "+title);
		
		Assert.assertTrue(
				title.contains("Swag Labs"),
				"Incorrect page title"
				);
	}
	
	@Test(priority=2)
	public void verifyLoginPage() {
		boolean loginDisplayed = driver.findElement(By.id("login-button")).isDisplayed();
		
		Assert.assertTrue(loginDisplayed, "Login button is not displayed");
		 System.out.println("Login page verified");
		
	}
	
	@Test(priority=3)
	public void validLogin() {
		
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		
		String url= driver.getCurrentUrl();
		
		Assert.assertTrue(url.toLowerCase().contains("demo"),
				"Login Failed");
		 System.out.println("Login successful");
	}
}
