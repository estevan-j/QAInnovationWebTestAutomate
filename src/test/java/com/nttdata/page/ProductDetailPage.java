package com.nttdata.page;

import org.openqa.selenium.By;

public class ProductDetailPage {
    public static By nombreProducto = By.cssSelector("h1.h1");
    public static By precioActual = By.cssSelector("span.current-price-value");
    public static By agregarUnidadesButton = By.cssSelector("button.bootstrap-touchspin-up");
    public static By agregarAlCarrito = By.cssSelector("button[data-button-action='add-to-cart']");
}
