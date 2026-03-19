package com.nttdata.steps;

import com.nttdata.screens.SauceCatalogScreen;
import net.serenitybdd.annotations.Step;
import org.junit.Assert;

public class SauceLabsCatalogSteps {

    SauceCatalogScreen catalog;

    @Step("Validar que la aplicación carga correctamente")
    public void validarVentanaInicial() {
        boolean resultado = catalog.validarPantallaInicial();
        Assert.assertTrue("La pantalla inicial no cargó correctamente", resultado);
    }

    @Step("Seleccionar producto: {0}")
    public void seleccionarProducto(String producto) {
        catalog.seleccionarProducto(producto);
    }

    @Step("Agregar {0} unidades al carrito")
    public void agregarUnidades(int unidades) {
        catalog.agregarUnidades(unidades);
    }

    @Step("Hacer clic en Add to Cart")
    public void clickAddToCart() {
        catalog.clickAddToCart();
    }

    @Step("Ir al carrito")
    public void clickCart() {
        catalog.clickCart();
    }

    @Step("Validar que el carrito actualizó el contador")
    public void validarContadorCarrito() {
        int actual = catalog.getCartCount();
        Assert.assertEquals(
                "[BUG REPORTADO] El carrito muestra " + actual + " producto(s) pero se esperaba 1. " +
                        "El APK acumula unidades incorrectamente al agregar un producto.",
                1,
                actual
        );
    }
}