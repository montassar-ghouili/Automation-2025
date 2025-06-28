package com.example.practiceautomation.po;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class MembershipPage extends PageObject {

	public MembershipPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
	}
	@FindBy(xpath =  "//*[@id='username']")
	private WebElement Identifiant;
	
	@FindBy(xpath =  "//*[@id='password']")
	private WebElement Password;

	@FindBy(xpath =  "//button[@name='login']")
	private WebElement submit;
	
	@FindBy(xpath =  "//a[normalize-space()='Memberships']")
	private WebElement memberships;
	
	@FindBy(xpath =  "//tbody/tr[1]/td[1]/a[1]")
	private WebElement A4QPack;
	
	@FindBy(xpath =  "//tbody/tr[2]/td[1]/a[1]")
	private WebElement ISTQBPack;
	
	@FindBy(xpath =  "//a[normalize-space()='Tableau de bord']")
	private WebElement Dashboard;
	
	@FindBy(xpath =  "//a[normalize-space()='Déconnexion']")
	private WebElement deconnexion;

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

	public WebElement getMemberships() {
		return memberships;
	}

	public void setMemberships(WebElement memberships) {
		this.memberships = memberships;
	}

	public WebElement getA4QPack() {
		return A4QPack;
	}

	public void setA4QPack(WebElement a4qPack) {
		A4QPack = a4qPack;
	}

	public WebElement getISTQBPack() {
		return ISTQBPack;
	}

	public void setISTQBPack(WebElement iSTQBPack) {
		ISTQBPack = iSTQBPack;
	}

	public WebElement getDashboard() {
		return Dashboard;
	}

	public void setDashboard(WebElement dashboard) {
		Dashboard = dashboard;
	}

	public WebElement getDeconnexion() {
		return deconnexion;
	}

	public void setDeconnexion(WebElement deconnexion) {
		this.deconnexion = deconnexion;
	}
	

}
