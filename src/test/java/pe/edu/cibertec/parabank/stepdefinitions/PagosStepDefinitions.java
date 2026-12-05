package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.*;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.Importes;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.TITULO;

public class PagosStepDefinitions {
    @When("paga un servicio con los siguientes datos")
    public void pagaElServicio(Beneficiario beneficiario) {
        theActorInTheSpotlight().attemptsTo(PagarServicio.conLosDatos(beneficiario));
    }

    @Then("ve el título de pago {string}")
    public void veElTitulo(String titulo) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElTituloDeOperacion.en(TITULO)).isEqualTo(titulo));
    }

    @Then("ve que el pago a {string} por {string} desde su cuenta principal fue exitoso")
    public void verificaElPago(String beneficiario, String monto) {
        Actor actor = theActorInTheSpotlight();
        String esperado = "Bill Payment to " + beneficiario + " in the amount of " + Importes.enDolares(monto)
                + " from account " + actor.recall(ClavesMemoria.CUENTA_PRINCIPAL) + " was successful.";
        actor.attemptsTo(Ensure.that(ElMensajeDePago.mostrado()).isEqualTo(esperado));
    }

    @Then("ve el error de pago {string}")
    public void veElError(String error) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElErrorDePago.mostrado()).isEqualTo(error));
    }
}
