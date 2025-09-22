package org.page;

import org.base.BaseClass;
import org.checkerframework.checker.index.qual.IndexFor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Registration extends BaseClass {

	public Registration() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//ul[@id='menu-1-a3137cb']")
	private WebElement loginBtn;

	@FindBy(xpath = "(//p[@class='woocommerce-form-row form-row'])[1]")
	private WebElement creatLogin;

	@FindBy(id = "reg_billing_first_name")
	private WebElement firstName;

	@FindBy(id = "reg_billing_last_name")
	private WebElement lastName;

	@FindBy(id = "reg_billing_phone")
	private WebElement phnNumber;

	@FindBy(id = "reg_billing_address_1")
	private WebElement add1;

	@FindBy(id = "reg_billing_city")
	private WebElement city;

	@FindBy(id = "reg_billing_postcode")
	private WebElement postCode;

	@FindBy(id = "reg_billing_country")
	private WebElement country;

	@FindBy(id = "reg_billing_state")
	private WebElement state;

	@FindBy(id = "reg_email")
	private WebElement email;

	@FindBy(id = "reg_password")
	private WebElement password;

	@FindBy(name = "register")
	private WebElement register;

	public WebElement getCreatLogin() {
		return creatLogin;
	}

	public WebElement getFirstName() {
		return firstName;
	}

	public WebElement getLastName() {
		return lastName;
	}

	public WebElement getPhnNumber() {
		return phnNumber;
	}

	public WebElement getAdd1() {
		return add1;
	}

	public WebElement getCity() {
		return city;
	}

	public WebElement getPostCode() {
		return postCode;
	}

	public WebElement getCountry() {
		return country;
	}

	public WebElement getState() {
		return state;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getRegister() {
		return register;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

}
