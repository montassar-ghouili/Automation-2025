package com.example.practiceautomation.po;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends PageObject {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @FindBy(xpath = "//img[@class='logo-main scale-with-grid']")
    private WebElement logo;

    @FindBy(xpath = "//div[@id='slide-2-layer-5']")
    private WebElement beginButton;

    @FindBy(xpath = "//*[@id='menu']/ul/li")
    private List<WebElement> menu;

    public List<WebElement> getMenu1() {
        return menu;
    }

    public void setMenu(List<WebElement> menu) {
        this.menu = menu;
    }
    
    
    public WebElement getLogo() {
        return logo;
    }

    public WebElement getBeginButton() {
        return beginButton;
    }

    public List<WebElement> getMenu() {
        return menu;
    }
}
