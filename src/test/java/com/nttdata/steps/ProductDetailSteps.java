package com.nttdata.steps;

import com.nttdata.page.ProductDetailPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailSteps {
    private WebDriver driver;

    public ProductDetailSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void incrementarCantidad(int veces) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductDetailPage.agregarUnidadesButton));
        for (int i = 1; i < veces; i++) {
            driver.findElement(ProductDetailPage.agregarUnidadesButton).click();
        }
    }

    public void agregarAlCarrito() {
        driver.findElement(ProductDetailPage.agregarAlCarrito).click();
    }

    public String obtenerNombreProducto() {
        return driver.findElement(ProductDetailPage.nombreProducto).getText();
    }

    public String obtenerPrecioActual() {
        return driver.findElement(ProductDetailPage.precioActual).getAttribute("content");
    }
}
