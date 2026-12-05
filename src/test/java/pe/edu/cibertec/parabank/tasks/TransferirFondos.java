package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import pe.edu.cibertec.parabank.questions.ElSaldo;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class TransferirFondos implements Task {
    private final String monto;
    public TransferirFondos(String monto) { this.monto = monto; }
    public static TransferirFondos por(String monto) { return instrumented(TransferirFondos.class, monto); }

    @Override
    @Step("{0} transfiere #monto de su cuenta principal a la nueva cuenta")
    public <T extends Actor> void performAs(T actor) {
        String principal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        String nueva = actor.recall(ClavesMemoria.NUEVA_CUENTA);
        actor.attemptsTo(ConsultarCuentas.enElResumen());
        actor.remember(ClavesMemoria.SALDO_INICIAL, ElSaldo.deLaCuenta(nueva).answeredBy(actor));
        actor.attemptsTo(Click.on(TRANSFERIR),
                WaitUntil.the(OPCION_DESTINO.of(nueva), isPresent()).forNoMoreThan(15).seconds(),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byValue(principal).from(ORIGEN),
                SelectFromOptions.byValue(nueva).from(DESTINO), Click.on(CONFIRMAR_TRANSFERENCIA),
                WaitUntil.the(TITULO_TRANSFERENCIA, isVisible()).forNoMoreThan(15).seconds());
    }
}
