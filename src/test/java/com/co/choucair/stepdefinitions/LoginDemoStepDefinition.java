package com.co.choucair.stepdefinitions;

import com.co.choucair.questions.ValidarLogin;
import com.co.choucair.tasks.Escribir;
import com.co.choucair.userinterfaces.AbrirDemoWeb;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actions.Open;

import static com.co.choucair.userinterfaces.LoginPage.LBL_PRODUCTO;
import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class LoginDemoStepDefinition {

    @Given("que el usuario pueda navegar en la web SauceDemo")
    public void queElUsuarioPuedaNavegarEnLaWeb() {
        //Se abre la url
        theActorInTheSpotlight().wasAbleTo(Open.browserOn(new AbrirDemoWeb()));

}
    @When("ingresa credenciales del login")
    public void ingresaCredencialesDelLogin() {
        //las credenciales de usuario
        theActorInTheSpotlight().attemptsTo(Escribir.lasCredencialesDeLogin());
    }
    @Then("usuario valida login exitoso")
    public void usuarioValidaLoginExitoso() {
        theActorInTheSpotlight().should(seeThat(
                ValidarLogin.Validar(LBL_PRODUCTO)
        ));    }
}
