package com.co.choucair.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class CompraPage {

    public static final Target BTN_AGREGAR_AL_CARRITO =
            Target.the("Agregar producto al carrito")
                    .located(By.id("add-to-cart-sauce-labs-backpack"));

    public static final Target BTN_CARRITO =
            Target.the("Icono carrito")
                    .located(By.className("shopping_cart_link"));

    public static final Target BTN_CHECKOUT =
            Target.the("Botón checkout")
                    .located(By.id("checkout"));

    public static final Target INPUT_NOMBRE =
            Target.the("Nombre del cliente")
                    .located(By.id("first-name"));

    public static final Target INPUT_APELLIDO =
            Target.the("Apellido del cliente")
                    .located(By.id("last-name"));

    public static final Target INPUT_POSTAL =
            Target.the("Código postal")
                    .located(By.id("postal-code"));

    public static final Target BTN_CONTINUE =
            Target.the("Botón continuar checkout")
                    .located(By.id("continue"));

    public static final Target BTN_FINISH =
            Target.the("Finalizar compra")
                    .located(By.id("finish"));

    public static final Target LBL_CONFIRMACION =
            Target.the("Mensaje confirmación compra")
                    .located(By.className("complete-header"));
}

