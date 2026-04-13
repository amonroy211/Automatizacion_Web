package com.co.choucair.runners;

import io.cucumber.junit.CucumberOptions;
import net.serenitybdd.cucumber.CucumberWithSerenity;
import org.junit.runner.RunWith;

@RunWith(CucumberWithSerenity.class)

@CucumberOptions(


        //features = "src/test/resources/features/serenityLogin.feature",

        features = "src/test/resources/features",
        glue = {"com.co.choucair.stepdefinitions","com.co.choucair.hooks"},
        plugin = {"pretty", "json:target/cucumber-reports/cucumber.json"},
        tags = "@Compra_Exitosa",
        snippets = CucumberOptions.SnippetType.CAMELCASE

        )
public class LoginRunner {

}
