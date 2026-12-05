package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class AbrirCuenta implements Task {
    private final String tipo;
    public AbrirCuenta(String tipo) { this.tipo = tipo; }
    public static AbrirCuenta deTipo(String tipo) { return instrumented(AbrirCuenta.class, tipo); }

    @Override
    @Step("{0} abre una nueva cuenta #tipo")
    public <T extends Actor> void performAs(T actor) {
        String principal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        actor.attemptsTo(Click.on(ABRIR_CUENTA),
                WaitUntil.the(OPCION_ORIGEN, isPresent()).forNoMoreThan(15).seconds(),
                SelectFromOptions.byVisibleText(tipo).from(TIPO),
                SelectFromOptions.byValue(principal).from(ORIGEN_APERTURA),
                Click.on(CONFIRMAR_APERTURA),
                WaitUntil.the(NUEVA_CUENTA, isVisible()).forNoMoreThan(15).seconds());
        String nueva = NUEVA_CUENTA.resolveFor(actor).getText();
        actor.remember(ClavesMemoria.NUEVA_CUENTA, nueva);
    }
}
