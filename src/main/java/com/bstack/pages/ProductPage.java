package com.bstack.pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import com.bstack.pages.LoginPage;

public class ProductPage {
	private WebDriver driver;

	public ProductPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	// locators

	@FindBy(xpath = "//p[@class='shelf-item__title']")
	List<WebElement> allProducts;
	@FindBy(xpath = "//div[@class='shelf-item__buy-btn']")
	List<WebElement> addToCartButtons;

	public int getCount() {
		return allProducts.size();

	}

	public void getProductDetails() {
		for (WebElement i : allProducts) {
			System.out.println(i.getText());
		}
		// return
	}

}
