package com.co.choucair.userinterfaces;


import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class LoginPage {
    //crear objetos tipo target
    public static  final Target USER_FILED =
            Target.the("Use fieldr").located(By.id("user-name"));
    public static final Target PASSWORD_FILED =
            Target.the("Password field").locatedBy("#password");
    public static final Target Login_Button=
            Target.the("login button").located(By.id("login-button"));
    public static final Target Login_ERROR=
            Target.the("login button").located(By.cssSelector("h3[data-test='error']"));
    public static final Target LBL_PRODUCTO =
            Target.the("Label Producto").located(By.xpath("//span[@class='title']"));



}
