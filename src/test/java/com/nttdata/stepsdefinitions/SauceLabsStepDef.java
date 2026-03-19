package com.nttdata.stepsdefinitions;

import com.nttdata.steps.SauceLabsCatalogSteps;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;

public class SauceLabsStepDef {

    @Steps
    SauceLabsCatalogSteps catalog;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoyEnLaApp() {
        catalog.validarVentanaInicial();
    }

    @And("valido que carguen correctamente los productos en la galeria")
    public void validarGaleria() {
        catalog.validarVentanaInicial();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agregarProducto(int unidades, String producto) {
        catalog.seleccionarProducto(producto);
        catalog.agregarUnidades(unidades);
        catalog.clickAddToCart();
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void validarCarrito() {
        catalog.clickCart();
        catalog.validarContadorCarrito();
    }
}