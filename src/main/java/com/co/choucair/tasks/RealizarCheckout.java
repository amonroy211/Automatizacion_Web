package com.co.choucair.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.Click;

import static com.co.choucair.userinterfaces.CompraPage.*;

public class RealizarCheckout implements Task {

    public static RealizarCheckout conDatos() {
        return Tasks.instrumented(RealizarCheckout.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Enter.theValue("Ariel").into(INPUT_NOMBRE),
                Enter.theValue("Monroy").into(INPUT_APELLIDO),
                Enter.theValue("500001").into(INPUT_POSTAL),
                Click.on(BTN_CONTINUE)
        );
    }
}

