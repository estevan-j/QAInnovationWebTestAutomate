package com.nttdata.steps;

import com.nttdata.page.CartPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartSteps {
    private WebDriver driver;

    public CartSteps(WebDriver driver) {
        this.driver = driver;
    }

    public String obtenerTituloCarrito() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(CartPage.tituloCarrito));
        return driver.findElement(CartPage.tituloCarrito).getText();
    }

    public String obtenerPrecioProducto() {
        return driver.findElement(CartPage.precioProducto).getText();
    }
}
