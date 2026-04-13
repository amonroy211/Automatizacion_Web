package com.co.choucair.tasks;


import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;

import static com.co.choucair.userinterfaces.CompraPage.*;

public class AgregarProductoAlCarrito implements Task {

    public static AgregarProductoAlCarrito ahora() {
        return Tasks.instrumented(AgregarProductoAlCarrito.class);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Click.on(BTN_AGREGAR_AL_CARRITO)
        );
    }
}
