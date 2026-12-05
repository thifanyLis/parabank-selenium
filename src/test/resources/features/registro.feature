@registro
Feature: Registro de clientes de ParaBank
  Como nuevo cliente quiero registrarme para acceder a la banca en línea.

  Background:
    Given que Ana está en el formulario de registro de ParaBank

  @smoke @regresion
  Scenario: Registrar un cliente con usuario generado dinámicamente
    When se registra con los siguientes datos
      | nombre       | Ana               |
      | apellido     | Torres            |
      | direccion    | Av. Los Olivos 123 |
      | ciudad       | Lima              |
      | estado       | Lima              |
      | codigoPostal | 15001             |
      | telefono     | 987654321         |
      | ssn          | 123456789         |
      | clave        | Prueba123         |
      | confirmacion | Prueba123         |
    Then ve la bienvenida con su usuario generado
    And ve la confirmación de registro "Your account was created successfully. You are now logged in."

  @validaciones @regresion
  Scenario Outline: Rechazar el registro cuando <caso>
    When se registra con los siguientes datos
      | nombre       | <nombre>       |
      | apellido     | Torres         |
      | direccion    | Av. Grau 456   |
      | ciudad       | Lima           |
      | estado       | Lima           |
      | codigoPostal | 15001          |
      | telefono     | 987654321      |
      | ssn          | <ssn>          |
      | clave        | Prueba123      |
      | confirmacion | <confirmacion> |
    Then ve el error de registro "<error>"

    Examples:
      | caso                         | nombre | ssn       | confirmacion | error                               |
      | el nombre está vacío         |        | 123456789 | Prueba123    | First name is required.             |
      | el seguro social está vacío  | Ana    |           | Prueba123    | Social Security Number is required. |
      | las contraseñas no coinciden | Ana    | 123456789 | Diferente123 | Passwords did not match.            |
