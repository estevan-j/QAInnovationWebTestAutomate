package com.nttdata.page;

import org.openqa.selenium.By;

public class CartModalPage {
    public static By nombreProducto = By.cssSelector("h6.product-name");
    public static By montoTotal = By.cssSelector("p.product-total span.value");
    public static By botonProcederCheckout = By.cssSelector("a.btn-primary[href*='cart?action=show']");
}
