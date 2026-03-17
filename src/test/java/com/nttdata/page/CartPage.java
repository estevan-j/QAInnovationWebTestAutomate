package com.nttdata.page;

import org.openqa.selenium.By;

public class CartPage {
    public static By tituloCarrito = By.cssSelector("h1.h1");
    public static By precioProducto = By.cssSelector("span.product-price strong");
    public static By botonFinalizarCompra = By.cssSelector("a.btn-primary[href*='order']");
}
