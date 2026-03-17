package com.nttdata.steps;

import com.nttdata.page.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsSteps {
    private WebDriver driver;

    public ProductsSteps(WebDriver driver) {
        this.driver = driver;
    }

    public void clickSobreProducto() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOfElementLocated(ProductsPage.primerProductoLink));
        driver.findElement(ProductsPage.primerProductoLink).click();
    }
}
