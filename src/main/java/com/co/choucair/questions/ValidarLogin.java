package com.co.choucair.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ValidarLogin implements Question<Boolean> {

    public Target elemento;

    public ValidarLogin(Target elemento) {
        this.elemento = elemento;
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        return elemento.resolveFor(actor).isVisible();
    }

    public static ValidarLogin Validar(Target elemento){
        return new ValidarLogin(elemento);
    }



}
