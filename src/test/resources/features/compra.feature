@compra
Feature: login test
    Como usuario quiero verificar las funcionalidades de login

 // Background:
   // Given que el usuario pueda navegar en la web SauceDemo

  Background:
    Given que el usuario pueda navegar en la web SauceDemo
    And ingresa credenciales del login

@Compra_Exitosa
  Scenario: Compra exitosa de un producto
    When el usuario agrega un producto al carrito
    And navega al carrito de compras
    And realiza el checkout con nombre, apellido y codigo postal
    And finaliza la compra
    Then visualiza el mensaje de confirmacion de compra




