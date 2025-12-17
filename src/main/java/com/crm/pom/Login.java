package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login {
@FindBy(name = "username")
private WebElement username;

@FindBy(css = "input[type='password']")
private WebElement password;

@FindBy(xpath = "//button[@type='submit']")
private WebElement login_button;

@FindBy(xpath = "//p[text()='Forgot your password? ']")
private WebElement forgot_password;

public Login(WebDriver driver) {
	PageFactory.initElements(driver,this);
}
public void username(String data) {
	username.sendKeys(data);
}
public WebElement username() {
	return username;
}
public void password(String data) {
	password.sendKeys(data);
}
public void loginButton() {
	login_button.click();
}
public void forgotpassword() {
	forgot_password.click();
}
}
