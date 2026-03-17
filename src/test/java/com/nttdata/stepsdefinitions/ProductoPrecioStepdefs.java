package com.nttdata.stepsdefinitions;

import com.nttdata.steps.*;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;

import static com.nttdata.core.DriverManager.getDriver;

public class ProductoPrecioStepdefs {

    private WebDriver driver;
    private String productoName;
    private double productoPrecio;
    private int cantidad;


    @Dado("estoy en la página de la tienda")
    public void estoyEnLaPaginaDeLaTienda() {
        driver = getDriver();
        driver.get("https://qalab.bensg.com/store/en/login?back=https%3A%2F%2Fqalab.bensg.com%2Fstore%2Fen%2Fcart%3Faction%3Dshow");
    }

    @Y("me logueo con mi email {string} y clave {string}")
    public void meLogueoConMiEmailYClave(String email, String clave) {
        LoginSteps loginSteps = new LoginSteps(driver);
        loginSteps.ingresoEmailYClave(email, clave);
        Assertions.assertFalse(loginSteps.existeErrorLogin(), "Login fallido: credenciales inválidas");
    }

    @Cuando("navego a la categoria {string} y subcategoria {string}")
    public void navegoALaCategoriaYSubcategoria(String categoria, String subcategoria) {
        HomeSteps homeSteps = new HomeSteps(driver);
        homeSteps.seleccionarCategoria(categoria.toLowerCase());
        CategorySteps categorySteps = new CategorySteps(driver);
        categorySteps.seleccionarSubcategoria(subcategoria.toLowerCase());
    }

    @Y("agrego {int} unidades del primer producto al carrito")
    public void agregoUnidadesDelPrimerProductoAlCarrito(int cantidad) {
        this.cantidad = cantidad;
        ProductsSteps productsSteps = new ProductsSteps(driver);
        productsSteps.clickSobreProducto();
        ProductDetailSteps productDetailSteps = new ProductDetailSteps(driver);
        this.productoName = productDetailSteps.obtenerNombreProducto();
        this.productoPrecio = Double.parseDouble(productDetailSteps.obtenerPrecioActual());
        productDetailSteps.incrementarCantidad(cantidad);
        productDetailSteps.agregarAlCarrito();
    }

    @Entonces("valido en el popup la confirmación del producto agregado")
    public void validoEnElPopupLaConfirmacionDelProductoAgregado() {
        CartModalSteps cartModalSteps = new CartModalSteps(driver);
        String nombreEnPopup = cartModalSteps.obtenerNombreProducto();
        Assertions.assertTrue(productoName.equalsIgnoreCase(nombreEnPopup),
                String.format("Producto no coincide. Detalle: %s, Popup: %s", productoName, nombreEnPopup));
    }

    @Y("valido en el popup que el monto total sea calculado correctamente")
    public void validoEnElPopupQueElMontoTotalSeaCalculadoCorrectamente() {
        CartModalSteps cartModalSteps = new CartModalSteps(driver);
        double costoEnvio = 7.00;
        double totalEsperado = (cantidad * productoPrecio) + costoEnvio;
        String montoEnPopup = cartModalSteps.obtenerMontoTotal().replace("PEN", "");
        double totalReal = Double.parseDouble(montoEnPopup);
        Assertions.assertEquals(totalEsperado, totalReal,
                String.format("Monto total incorrecto. Esperado: %.2f, Obtenido: %.2f", totalEsperado, totalReal));
    }

    @Cuando("finalizo la compra")
    public void finalizoLaCompra() {
        CartModalSteps cartModalSteps = new CartModalSteps(driver);
        cartModalSteps.clickProcederCheckout();
    }

    @Entonces("valido el titulo de la pagina del carrito")
    public void validoElTituloDeLaPaginaDelCarrito() {
        CartSteps cartSteps = new CartSteps(driver);
        Assertions.assertTrue(cartSteps.obtenerTituloCarrito().equalsIgnoreCase("Shopping Cart"),
                "El título del carrito no coincide");
    }

    @Y("vuelvo a validar el calculo de precios en el carrito")
    public void vuelvoAValidarElCalculoDePreciosEnElCarrito() {
        CartSteps cartSteps = new CartSteps(driver);
        double totalEsperado = cantidad * productoPrecio;
        String precioEnCarrito = cartSteps.obtenerPrecioProducto().replace("PEN", "");
        double totalReal = Double.parseDouble(precioEnCarrito);
        Assertions.assertEquals(totalEsperado, totalReal,
                String.format("Precio en carrito incorrecto. Esperado: %.2f, Obtenido: %.2f", totalEsperado, totalReal));
    }


}
