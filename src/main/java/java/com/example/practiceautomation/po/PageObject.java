package com.example.practiceautomation.po;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PageObject {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions action;
    //protected Logger log;
    public Logger log;

    public PageObject(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // ✅ Compatible Selenium 4
        this.action = new Actions(driver);

        log = Logger.getLogger(PageObject.class.getName());
        log.setLevel(Level.INFO);
    }

    // Capture d’écran complète dans ~/imprimeEcran
    public void takeScreenshot(String baseFilename) {
        String folderPath = System.getProperty("user.home") + "/imprimeEcran";
        File directory = new File(folderPath);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File sourceFile = screenshot.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File destinationFile = new File(folderPath + "/" + baseFilename + "_" + timestamp + ".png");

        try {
            FileUtils.copyFile(sourceFile, destinationFile);
            log.info("Capture enregistrée : " + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            log.severe("Erreur lors de la capture : " + e.getMessage());
        }
    }

    // Capture d’un élément spécifique
    public void takeScreenshot(String baseFilename, WebElement element) {
        File sourceFile = element.getScreenshotAs(OutputType.FILE);
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        File destinationFile = new File(System.getProperty("user.home") + "/imprimeEcran/" + baseFilename + "_" + timestamp + ".png");

        try {
            FileUtils.copyFile(sourceFile, destinationFile);
            log.info("Capture élément : " + destinationFile.getAbsolutePath());
        } catch (IOException e) {
            log.severe("Erreur capture élément : " + e.getMessage());
        }
    }

    // Effectue un clic sécurisé sur un élément
    public void perform(WebElement element) {
        try {
            action.moveToElement(element).click().perform();
            log.info("Clic sur : " + element.toString());
        } catch (Exception e) {
            log.warning("Erreur lors du clic : " + e.getMessage());
        }
    }

    // Gère une alerte et retourne son texte
    public String closeAlertAndGetItsText() {
        try {
            Alert alert = driver.switchTo().alert();
            String alertText = alert.getText();
            alert.accept();
            log.info("Alerte acceptée : " + alertText);
            return alertText;
        } catch (Exception e) {
            log.warning("Aucune alerte trouvée.");
            return "";
        }
    }
}
