package com.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(id = "login-username")
	WebElement txtEmail;
	@FindBy(id = "login-password")
	WebElement txtPassword;
	@FindBy(id = "login-remember")
	WebElement checkRemember;
	@FindBy(xpath = "//*[@id=\"login_form\"]/div[5]/div/button")
	WebElement btnLogIn;

	public LoginPage(WebDriver driver) {

		PageFactory.initElements(driver,this);
	}
	
	public void email(String uname)
	{
		txtEmail.sendKeys(uname);
	}
	public void password(String pass)
	{
		txtPassword.sendKeys(pass);
	}
	public void remember()
	{
		checkRemember.click();
	}
	public void logIn()
	{
		btnLogIn.click();
	}
}
