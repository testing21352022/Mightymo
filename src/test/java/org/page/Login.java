package org.page;


import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login extends Registration {

	public Login() {
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "(//i[@class='far fa-user-circle'])[1]")
	private WebElement loginBtn;

	@FindBy(id = "username")
	private WebElement username;

	@FindBy(id = "password")
	private WebElement password;

	@FindBy(name = "login")
	private WebElement btnLogin;

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public WebElement getUsername() {
		return username;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getBtnLogin() {
		return btnLogin;
	}

}
