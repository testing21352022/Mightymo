package org.page;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Product extends Registration {
	
	public Product() {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "(//a[@class='wd-fill'])[1]")
	private WebElement storageSheds;
	
	@FindBy(xpath = "(//h3[@class='wd-entities-title'])[1]")
	private WebElement product1;
	
	@FindBy(id = "colour")
	private WebElement productColour;
	
	@FindBy(id = "floor-raising-support-frame")
	private WebElement frsf;
	
	@FindBy(id = "add-door-to-back-wall")
	private WebElement addDoor;
	
	@FindBy(id = "sunlite")
	private WebElement sunlite;
	
	@FindBy (xpath = "//input[@class='plus']")
	private WebElement qtyBtn;
	
	@FindBy(xpath = "(//button[@type='submit'])[5]")
	private WebElement addtoCart;
	
	@FindBy(xpath = "(//a[@class='elementor-button elementor-button--view-cart elementor-size-md'])[3]")
	private WebElement viewCart;
	
	@FindBy(xpath = "//input[@id='shipping_method_0_free_shipping7']")
	private WebElement shipping;
	
	@FindBy(xpath = "//div[@class='wc-proceed-to-checkout']")
	private WebElement checkOut;
	
	public WebElement getViewCart() {
		return viewCart;
	}

	public WebElement getShipping() {
		return shipping;
	}

	public WebElement getCheckOut() {
		return checkOut;
	}

	public WebElement getStorageSheds() {
		return storageSheds;
	}

	public WebElement getProduct1() {
		return product1;
	}

	public WebElement getProductColour() {
		return productColour;
	}

	public WebElement getFrsf() {
		return frsf;
	}

	public WebElement getAddDoor() {
		return addDoor;
	}

	public WebElement getSunlite() {
		return sunlite;
	}

	public WebElement getQtyBtn() {
		return qtyBtn;
	}

	public WebElement getAddtoCart() {
		return addtoCart;
	}
	

























}














