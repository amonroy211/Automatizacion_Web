@Login
Feature: login test
    Como usuario quiero verificar las funcionalidades de login

  Background:
    Given que el usuario pueda navegar en la web SauceDemo

@Happy_path
  Scenario: login exitoso con credenciales correctas
    When ingresa credenciales del login
    Then usuario valida login exitoso

#@ErrorLogin
 # Scenario: : Login fallido con credenciales inválidas
   # When el usuario ingresa el usuario "invalid_user" y la contraseña "wrong_password"
   # Then debería ver el mensaje de error "Epic sadface: Username and password do not match any user in this service"