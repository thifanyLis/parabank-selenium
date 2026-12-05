package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import java.math.BigDecimal;
import pe.edu.cibertec.parabank.questions.*;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Importes;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class CuentasStepDefinitions {
    @When("abre una nueva cuenta de tipo {string}")
    public void abreLaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipo));
    }

    @Then("debería ver el mensaje {string}")
    public void veElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElTituloDeOperacion.en(
                mensaje.equals("Account Opened!") ? TITULO_APERTURA : TITULO_TRANSFERENCIA)).isEqualTo(mensaje));
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiere(String monto) {
        theActorInTheSpotlight().attemptsTo(TransferirFondos.por(monto));
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void verificaLaTransferencia(String monto) {
        Actor actor = theActorInTheSpotlight();
        String esperado = monto + " has been transferred from account #" + actor.recall(ClavesMemoria.CUENTA_PRINCIPAL)
                + " to account #" + actor.recall(ClavesMemoria.NUEVA_CUENTA) + ".";
        actor.attemptsTo(Ensure.that(LaConfirmacionDeTransferencia.mostrada()).isEqualTo(esperado));
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void verificaElSaldo(String incremento) {
        Actor actor = theActorInTheSpotlight();
        BigDecimal inicial = actor.recall(ClavesMemoria.SALDO_INICIAL);
        String nueva = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(ConsultarCuentas.enElResumen(),
                Ensure.that(ElSaldo.deLaCuenta(nueva)).isEqualTo(inicial.add(Importes.valor(incremento))));
    }
}
