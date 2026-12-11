package com.universite.gestion.cucumber;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class HomePage {

    private static final By NOM = By.id("nom");
    private static final By EMAIL = By.id("email");
    private static final By AJOUTER = By.id("ajouter");
    private static final By MESSAGE = By.id("message");
    private static final By ETUDIANTS = By.cssSelector("#liste .etudiant");

    private final WebDriver driver;
    private final String url;

    public HomePage(WebDriver driver, String url) {
        this.driver = driver;
        this.url = url;
    }

    public void ouvrir() {
        driver.get(url);
    }

    public void ajouter(String nom, String email) {
        saisir(NOM, nom);
        saisir(EMAIL, email);
        driver.findElement(AJOUTER).click();
    }

    public List<String> noms() {
        return driver.findElements(ETUDIANTS).stream()
                .map(WebElement::getText)
                .toList();
    }

    public String message() {
        return driver.findElement(MESSAGE).getText();
    }

    private void saisir(By champ, String valeur) {
        if (!valeur.isEmpty()) {
            driver.findElement(champ).sendKeys(valeur);
        }
    }
        public void recharger() {
        driver.navigate().refresh();
    }
}