package com.nttdata.steps;

import com.nttdata.page.CartModalPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CartModalSteps {
    private WebDriver driver;

    public CartModalSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void clickProcederCheckout() {
        driver.findElement(CartModalPage.botonProcederCheckout).click();
    }

    public String obtenerNombreProducto(){
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(4));
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartModalPage.nombreProducto));
        return driver.findElement(CartModalPage.nombreProducto).getText();
    }
    public String obtenerMontoTotal(){
        return driver.findElement(CartModalPage.montoTotal).getText();
    }

}
