package com.co.choucair.hooks;

import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;

import io.cucumber.java.Before;
import io.cucumber.java.After;


import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;

public class Hooks {
    @Before( order = 0 )
    public void configuracionBaseUrl(){
        //darle entrada a iniciar el proceso
        OnStage.setTheStage(new OnlineCast());
        //Nombre del actor
        theActorCalled("Actor");
    }

   @After(order = 1)
    public void  tearDown(){OnStage.drawTheCurtain();}




}
