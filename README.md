# ParaBank - Serenity BDD + Screenplay

Proyecto de pruebas de interfaz sobre la banca en línea **ParaBank**:
<https://parabank.parasoft.com/parabank>

Las pruebas se escriben en **Cucumber (Gherkin)**, se implementan con el patrón **Screenplay** de **Serenity BDD** y se ejecutan en **Chrome** con Selenium WebDriver.

Incluye el escenario inicial y la solución de registro, apertura de cuentas, transferencia y pago de servicios de la práctica T2.

## Tecnologías

| Herramienta              | Versión | Uso                                              |
|--------------------------|---------|--------------------------------------------------|
| Java                     | 21      | Lenguaje del proyecto                            |
| Maven                    | 3.9+    | Dependencias, compilación y ejecución            |
| Serenity BDD             | 5.4.2   | Screenplay, esperas y reportes                   |
| Cucumber                 | 8.0.4   | Escenarios en Gherkin                            |
| JUnit Platform (JUnit 6) | 6.1.3   | Motor que lanza la suite de Cucumber             |
| Maven Failsafe           | 3.5.4   | Ejecuta las pruebas en la fase `integration-test` |

## Requisitos previos

- JDK 21 configurado en el proyecto (en IntelliJ: File > Project Structure > SDK).
- Maven 3.9 o superior, o el Maven que trae IntelliJ.
- Google Chrome. No hace falta descargar `chromedriver`, Selenium lo gestiona solo.

## Cómo ejecutar

Desde la raíz del proyecto:

```bash
mvn clean verify
```

Solo un grupo de escenarios (en PowerShell las comillas son obligatorias):

```bash
mvn clean verify "-Dcucumber.filter.tags=@registro"
```

Sin abrir la ventana del navegador:

```bash
mvn clean verify "-Dheadless.mode=true"
```

El reporte queda en `target/site/serenity/index.html`.

Antes de empezar, ejecuta `mvn clean verify` una vez. El escenario `@inicio` debe pasar en verde. Si pasa, tu entorno está listo.

## Estructura del proyecto

```
parabank-selenium
├── pom.xml
└── src/test
    ├── java/pe/edu/cibertec/parabank
    │   ├── runners/          CucumberTestSuite (punto de entrada)
    │   ├── stepdefinitions/  Hooks, ParameterDefinitions y los steps de cada feature
    │   ├── tasks/            Acciones de negocio del actor
    │   ├── interactions/     Acciones pequeñas y reutilizables (EscribirSiHayValor)
    │   ├── questions/        Lo que el actor lee de la pantalla
    │   ├── userinterfaces/   Localizadores (Target) de cada página
    │   ├── models/           Datos de prueba (Cliente)
    │   └── utils/            ClavesMemoria y DatosDePrueba
    └── resources
        ├── features/         inicio, registro, cuentas y pagos
        ├── serenity.conf     Navegador, esperas y URLs por entorno
        ├── junit-platform.properties
        ├── cucumber.properties
        ├── logging.properties
        └── simplelogger.properties
```

## Lo que ya está listo

- `pom.xml` con todas las dependencias.
- `serenity.conf` con la URL de ParaBank y las páginas `home.page`, `register.page` y `overview.page`.
- `Hooks` que preparan el escenario (`OnStage` + `OnlineCast`) y cierran el navegador al final.
- `ParameterDefinitions` con el tipo `{actor}`.
- Escenario de ejemplo `inicio.feature` con su Task, Question y UserInterface. Úsalo como modelo.
- `EscribirSiHayValor`: escribe en un campo solo si el valor no está vacío. Sirve para los escenarios de validación.
- `Cliente`: modelo con los campos del formulario de registro.
- `DatosDePrueba.usuarioAleatorio()`: genera un usuario distinto en cada ejecución.
- `ClavesMemoria`: nombres de las claves para `actor.remember(...)` y `actor.recall(...)`.

## Funcionalidades implementadas

### 1. Registro de clientes (`registro.feature`)

- Registro exitoso y tres ejemplos de validación: nombre vacío, SSN vacío y contraseñas distintas.
- La tabla vertical se convierte a `Cliente` mediante `@DataTableType` en `ParameterDefinitions`.
- `RegistrarCliente` completa el formulario y recuerda el usuario generado con `DatosDePrueba.usuarioAleatorio()`. La consola muestra `Usuario generado para Ana: alumno...`.
- Las Questions comprueban el título de bienvenida, el mensaje de éxito y los errores del formulario.

### 2. Apertura de cuentas y transferencias (`cuentas.feature`)

- El escenario original está implementado y habilitado, sin `@pendiente`.
- El Background registra un cliente nuevo reutilizando `RegistrarCliente` y consulta su cuenta principal.
- `AbrirCuenta` abre una cuenta SAVINGS y recuerda su número. `TransferirFondos` consulta y recuerda el saldo inicial antes de transferir.
- Se comprueban ambos títulos de éxito, el monto, la cuenta de origen, la cuenta de destino y el saldo final: `saldo inicial + incremento`.
- Los saldos usan `BigDecimal`; no se supone ningún saldo inicial fijo.

### 3. Pago de servicios (`pagos.feature`)

- Scenario Outline con Luz del Sur (120.50) y Sedapal (45), y un caso de cuentas que no coinciden.
- La tabla vertical se convierte al modelo `Beneficiario` con `@DataTableType`.
- `PagarServicio` selecciona la cuenta principal recordada. Los campos se localizan por `name`, independiente de los IDs dinámicos.
- Las Questions verifican el título, el mensaje completo con dos decimales y cuenta real, y el error de verificación.

## Cómo leer la solución

El flujo es: **Feature → StepDefinitions → Tasks → UserInterfaces**, y las verificaciones usan **Questions → Ensure**.

Los steps expresan las acciones de negocio. Las Tasks interactúan con el navegador usando acciones Screenplay; los Target de `userinterfaces` contienen los localizadores. No hay llamadas directas de Selenium en los steps ni pausas con `Thread.sleep`.

La memoria de cada actor utiliza las claves `USUARIO`, `CUENTA_PRINCIPAL`, `NUEVA_CUENTA` y `SALDO_INICIAL`. Cada escenario inicia una sesión nueva, registra su propio cliente y cierra el navegador al finalizar.

### Ejecutar cada pregunta

Desde IntelliJ, en Run Anything, o desde una terminal con Maven en el PATH:

```bash
mvn clean verify "-Dheadless.mode=true" "-Dcucumber.filter.tags=@registro"
mvn clean verify "-Dheadless.mode=true" "-Dcucumber.filter.tags=@cuentas"
mvn clean verify "-Dheadless.mode=true" "-Dcucumber.filter.tags=@pagos"
```

La suite completa contiene **9 casos**: 1 de inicio, 4 de registro, 1 de cuentas y 3 de pagos.

```bash
mvn clean verify "-Dheadless.mode=true"
```

Para observar Chrome, utiliza `"-Dheadless.mode=false"`. El reporte `target/site/serenity/index.html` permite revisar los pasos y sus capturas. `clean` reemplaza los resultados de la ejecución anterior.

El `argLine` del `pom.xml` mantiene entre comillas la ruta de `logging.properties` para que Java pueda iniciar aunque la carpeta del proyecto tenga espacios.

Si el reporte aparece como texto sin diseño, comprueba que existan `target/site/serenity/css` y `target/site/serenity/scripts`. El POM extrae los recursos oficiales de Serenity en `generate-test-resources`, ya que la búsqueda automática de recursos de Serenity 5.4.2 falla cuando la ruta del repositorio Maven contiene espacios. Para reparar un reporte existente sin repetir los tests:

```bash
mvn generate-test-resources serenity:aggregate
```

Después recarga el reporte con `Ctrl+F5`. La compilación usa `maven.compiler.release=21` para compilar contra Java 21 aunque Maven se ejecute con un JDK posterior. El plugin JAR omite archivos vacíos porque todo el código del proyecto está en `src/test`.

La pregunta 4 corresponde a los ejercicios realizados y publicados durante clase; no se sustituye con estos escenarios.

### Validación realizada

Ejecución del 4 de diciembre de 2026 con JDK 21 y Chrome en modo headless:

| Ejecución | Casos aprobados | Resultado |
|-----------|-----------------|-----------|
| `@inicio` | 1 | BUILD SUCCESS |
| `@registro` | 4 | BUILD SUCCESS |
| `@cuentas` | 1 | BUILD SUCCESS |
| `@pagos` | 3 | BUILD SUCCESS |
| Suite completa | 9, sin fallos, errores ni omitidos | BUILD SUCCESS |

Estos resultados corresponden a esa ejecución contra el sitio compartido; cada nueva ejecución vuelve a consultar los datos disponibles.

## Tags

| Tag             | Uso                                                          |
|-----------------|--------------------------------------------------------------|
| `@inicio`       | Escenario de ejemplo                                         |
| `@registro`     | Registro de clientes                                         |
| `@cuentas`      | Apertura de cuentas y transferencias                         |
| `@pagos`        | Pago de servicios                                            |
| `@smoke`        | Flujos principales                                           |
| `@regresion`    | Todos los casos funcionales                                  |
| `@validaciones` | Mensajes de error de formularios                             |
| `@pendiente`    | Escenarios sin implementar. Se excluyen al ejecutar sin filtro |

## Consideraciones sobre ParaBank

- Es un sitio de demostración compartido. Los usuarios registrados pueden desaparecer cuando el sitio se reinicia, por eso cada ejecución registra su propio cliente.
- Los saldos dependen de la configuración del sitio, que puede cambiar. No escribas montos de saldo fijos en el código; compara contra lo que el actor recordó.
- Las listas de cuentas de los formularios se cargan después de que se abre la página. Usa `WaitUntil` en lugar de `Thread.sleep`.
- En Bill Pay algunos campos generan su `id` de forma aleatoria. Elige un localizador estable.

## Problemas comunes

| Síntoma | Solución |
|---------|----------|
| `Undefined step` | El texto del step no coincide con la anotación (tildes, espacios). |
| `NullPointerException` en `theActorInTheSpotlight` | Falta el paso `Given` que crea al actor. |
| Los cambios no se reflejan | Ejecuta con `mvn clean verify`, no con el botón Rerun. |
| Caracteres raros en la consola | En IntelliJ: Settings > Editor > General > Console, codificación UTF-8. |
