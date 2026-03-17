package com.nttdata.steps;

import com.nttdata.page.CategoryPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CategorySteps {
    private WebDriver driver;

    public CategorySteps(WebDriver driver) {
        this.driver = driver;
    }

    public void seleccionarSubcategoria(String subcategoria) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(CategoryPage.subcategoriaLinkByText(subcategoria)));
        driver.findElement(CategoryPage.subcategoriaLinkByText(subcategoria)).click();
    }
}
