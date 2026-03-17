package com.nttdata.steps;

import com.nttdata.page.HomePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomeSteps {
    private WebDriver driver;

    public HomeSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void seleccionarCategoria(String categoria) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(HomePage.logo));
        wait.until(ExpectedConditions.elementToBeClickable(HomePage.categoriaLinkByText(categoria)));
        driver.findElement(HomePage.categoriaLinkByText(categoria)).click();
    }
}
