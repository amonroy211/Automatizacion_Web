package com.co.choucair.tasks;

import net.bytebuddy.asm.Advice;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;

import static com.co.choucair.userinterfaces.LoginPage.*;
import static net.serenitybdd.screenplay.Tasks.instrumented;

public class Escribir implements Task {
    public static Performable lasCredencialesDeLogin(){
        return Tasks.instrumented(Escribir.class);

    }

    @Override
    public  <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(Enter.theValue("standard_user").into(USER_FILED),
                Enter.theValue("secret_sauce").into(PASSWORD_FILED),
                Click.on(Login_Button));
    }
}
