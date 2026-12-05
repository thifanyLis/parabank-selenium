package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.*;

public class ConsultarCuentas {
    public static Performable enElResumen() {
        return Task.where("{0} consulta Accounts Overview", Click.on(RESUMEN),
                WaitUntil.the(PRIMERA_CUENTA, isVisible()).forNoMoreThan(15).seconds());
    }
    private ConsultarCuentas() { }
}
