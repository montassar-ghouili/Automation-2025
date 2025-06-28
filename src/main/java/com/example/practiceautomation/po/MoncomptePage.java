package com.example.practiceautomation.po;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MoncomptePage extends PageObject {
	public MoncomptePage(WebDriver driver) {
		super(driver);
		
	}
	
	@FindBy(xpath =  "//*[@id='username']")
	private WebElement Identifiant;
	
	@FindBy(xpath =  "//*[@id='password']")
	private WebElement Password;

	@FindBy(xpath =  "//*[@id='customer_login']/div[1]/form/p[3]/button")
	private WebElement submit;
	
	@FindBy(xpath =  "//a[normalize-space()='Déconnexion']")
	private WebElement deconnexion;
	
	@FindBy(xpath =  "//a[normalize-space()='Memberships']")
	private WebElement memberships;
	
	
	@FindBy(css =  "div.alert_wrapper")
	private WebElement errorMessage;


	public WebElement getIdentifiant() {
		return Identifiant;
	}


	public void setIdentifiant(WebElement identifiant) {
		Identifiant = identifiant;
	}


	public WebElement getPassword() {
		return Password;
	}


	public void setPassword(WebElement password) {
		Password = password;
	}


	public WebElement getSubmit() {
		return submit;
	}


	public void setSubmit(WebElement submit) {
		this.submit = submit;
	}


	public WebElement getDeconnexion() {
		return deconnexion;
	}


	public void setDeconnexion(WebElement deconnexion) {
		this.deconnexion = deconnexion;
	}


	public WebElement getMemberships() {
		return memberships;
	}


	public void setMemberships(WebElement memberships) {
		this.memberships = memberships;
	}


	public WebElement getErrorMessage() {
		return errorMessage;
	}


	public void setErrorMessage(WebElement errorMessage) {
		this.errorMessage = errorMessage;
	}
	

}
