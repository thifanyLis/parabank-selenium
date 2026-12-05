@cuentas
Feature: Apertura de cuentas y transferencia de fondos

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario: Abrir una cuenta de ahorros y transferirle fondos
    When abre una nueva cuenta de tipo "SAVINGS"
    Then debería ver el mensaje "Account Opened!"
    When transfiere "50" dólares de su cuenta principal a la nueva cuenta
    Then debería ver el mensaje "Transfer Complete!"
    And debería ver que se transfirieron "$50.00" de su cuenta principal a la nueva cuenta
    And el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en "$50.00"
