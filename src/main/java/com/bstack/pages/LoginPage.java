package com.bstack.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage {
	private WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(xpath = "//span[@id='signin']")
	private WebElement signin;

	@FindBy(xpath = "//div[@class=' css-1wa3eu0-placeholder' and normalize-space()='Select Username']")
	private WebElement usernamedropdown;

	@FindBy(xpath = "//div[text()='demouser']")
	private WebElement username;

	@FindBy(xpath = "//div[@class=' css-1wa3eu0-placeholder' and normalize-space()='Select Password']")
	private WebElement passworddropdown;

	@FindBy(xpath = "//div[text()='testingisfun99']")
	private WebElement password;

	@FindBy(xpath = "//button[text()='Log In']")
	private WebElement loginbutton;

	@FindBy(xpath = "//div[text()='//span[text()='Logout']']")
	private WebElement logoutbutton;

	@FindBy(xpath = "//h3[@class='api-error']")
	private WebElement errormsg;

	@FindBy(xpath = "//p[@class='shelf-item__title']")
	private WebElement productList;

	public void getSignIn() {
		signin.click();
	}

	public void dologin(String username, String password) {
		usernamedropdown.click();
		driver.findElement(By.xpath("//div[text()='" + username + "']")).click();
		// username.click();
		passworddropdown.click();
		driver.findElement(By.xpath("//div[text()='" + password + "']")).click();
		// password.click();
		loginbutton.click();

	}

	public void clickLoginWithoutCredentials() {
		signin.click();
		loginbutton.click();
	}

	public boolean isLogoutVisible() {
		return logoutbutton.isDisplayed();

	}

	public boolean isProductPageLoaded() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(productList));
		return productList.isDisplayed();
	}

	public boolean isUserLoggedIn() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.urlContains("signin=true"));
		return driver.getCurrentUrl().contains("signin=true");
	}

	public boolean isErrorDisplayed() {
		return errormsg.isDisplayed();
	}
}