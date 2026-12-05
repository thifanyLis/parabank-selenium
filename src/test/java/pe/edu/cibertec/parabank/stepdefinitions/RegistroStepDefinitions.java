package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.*;
import pe.edu.cibertec.parabank.tasks.*;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ERRORES;

public class RegistroStepDefinitions {
    @Given("que {actor} está en el formulario de registro de ParaBank")
    public void abreElRegistro(Actor actor) {
        actor.wasAbleTo(AbrirParaBank.enLaPaginaPrincipal(), IrAlRegistro.desdeLaPaginaPrincipal());
    }

    @When("se registra con los siguientes datos")
    public void seRegistra(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conLosDatos(cliente));
    }

    @Then("ve la bienvenida con su usuario generado")
    public void veLaBienvenida() {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(Ensure.that(ElTitulo.deLaPagina())
                .isEqualTo("Welcome " + actor.recall(ClavesMemoria.USUARIO)));
    }

    @Then("ve la confirmación de registro {string}")
    public void veLaConfirmacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElMensajeDeRegistro.mostrado()).isEqualTo(mensaje));
    }

    @Then("ve el error de registro {string}")
    public void veElError(String error) {
        theActorInTheSpotlight().attemptsTo(
                WaitUntil.the(ERRORES, isVisible()).forNoMoreThan(15).seconds(),
                Ensure.that(LosErroresDeRegistro.mostrados()).contains(error));
    }

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esClienteRegistrado(Actor actor) {
        Cliente cliente = new Cliente("Ana", "Torres", "Av. Los Olivos 123", "Lima", "Lima",
                "15001", "987654321", "123456789", DatosDePrueba.usuarioAleatorio(), "Prueba123", "Prueba123");
        actor.wasAbleTo(AbrirParaBank.enLaPaginaPrincipal(), IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conLosDatos(cliente));
        actor.attemptsTo(Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + cliente.usuario()),
                ConsultarCuentas.enElResumen());
        actor.remember(ClavesMemoria.CUENTA_PRINCIPAL, LaCuentaPrincipal.delResumen().answeredBy(actor));
    }
}
