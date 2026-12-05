@pagos
Feature: Pago de servicios desde ParaBank
  Como cliente quiero pagar mis servicios desde mi cuenta principal.

  Background:
    Given que Ana es un cliente registrado en ParaBank

  @smoke @regresion
  Scenario Outline: Pagar el servicio de <beneficiario>
    When paga un servicio con los siguientes datos
      | nombre       | <beneficiario> |
      | direccion    | Av. Arequipa 250 |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | cuenta       | 123456         |
      | verificacion | 123456         |
      | monto        | <monto>        |
    Then ve el título de pago "Bill Payment Complete"
    And ve que el pago a "<beneficiario>" por "<monto>" desde su cuenta principal fue exitoso

    Examples:
      | beneficiario | monto  |
      | Luz del Sur  | 120.50 |
      | Sedapal      | 45     |

  @validaciones @regresion
  Scenario: Rechazar el pago cuando la verificación de cuenta no coincide
    When paga un servicio con los siguientes datos
      | nombre       | Sedapal          |
      | direccion    | Av. Arequipa 250 |
      | ciudad       | Lima             |
      | estado       | Lima             |
      | codigoPostal | 15001            |
      | telefono     | 987654321        |
      | cuenta       | 123456           |
      | verificacion | 654321           |
      | monto        | 45               |
    Then ve el error de pago "The account numbers do not match."
