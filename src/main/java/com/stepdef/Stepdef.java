package com.stepdef;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.cucumber.java.en.*;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Stepdef {
	WebDriver driver;
	@Given("Open the browser")
	public void open_the_browser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
	    
	    
	}

	@Given("pass the Automation URL {string}")
	public void pass_the_automation_url(String URL) {
		driver.get(URL);
		
	    
	    
	}

	@When("click on the login button")
	public void click_on_the_login_button() {
	    
		
		driver.findElement(By.xpath("//i[@class='fa fa-lock']")).click();

		
		
	}

	@When("Enter the username {string}")
	public void enter_the_username(String string) {
	    
		driver.findElement(By.xpath("(//input[@name='email'])[1]")).sendKeys("akhtertaslima@gmail.com"); 
	}

	@When("Enter the password {string}")
	public void enter_the_password(String string) {
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("Reham@2010");
	    
	    
	}

	@When("click on Login button")
	public void click_on_login_button() {
		
		driver.findElement(By.xpath("//*[text()='Login']")).click();
	    
	    
	}

	@Then("Validate Login is Successful")
	public void validate_login_is_successful() {
		
		Boolean status = driver.findElement(By.xpath("//*[contains(text(), 'Logout')]")).isDisplayed();
		System.out.println("Log out button there or not = " + status);
	}

	@Given("Quit the browser")
	public void quit_the_browser() {
	    driver.quit();
	    
	}


}
