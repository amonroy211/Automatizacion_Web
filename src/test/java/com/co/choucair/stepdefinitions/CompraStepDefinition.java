package com.co.choucair.stepdefinitions;


import com.co.choucair.tasks.*;
import com.co.choucair.questions.ValidarLogin;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static com.co.choucair.userinterfaces.CompraPage.LBL_CONFIRMACION;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class CompraStepDefinition {

    @When("el usuario agrega un producto al carrito")
    public void ingresaProducto() {
        theActorInTheSpotlight().attemptsTo(
                AgregarProductoAlCarrito.ahora()
        );
    }

    @When("navega al carrito de compras")
    public void navegaCarrito() {
        theActorInTheSpotlight().attemptsTo(
                IrAlCarrito.ahora()
        );
    }

    @When("realiza el checkout con nombre, apellido y codigo postal")
    public void checkout() {
        theActorInTheSpotlight().attemptsTo(
                RealizarCheckout.conDatos()
        );
    }

    @When("finaliza la compra")
    public void finalizaCompra() {
        theActorInTheSpotlight().attemptsTo(
                FinalizarCompra.ahora()
        );
    }

    @Then("visualiza el mensaje de confirmacion de compra")
    public void validaCompra() {
        theActorInTheSpotlight().should(
                seeThat(ValidarLogin.Validar(LBL_CONFIRMACION))
        );
    }
}
