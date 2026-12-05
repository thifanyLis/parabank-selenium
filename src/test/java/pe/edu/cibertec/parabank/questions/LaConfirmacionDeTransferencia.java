package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.MENSAJE_TRANSFERENCIA;

public class LaConfirmacionDeTransferencia {
    public static Question<String> mostrada() {
        return Question.about("el monto y las cuentas de la transferencia").answeredBy(actor ->
                MENSAJE_TRANSFERENCIA.resolveFor(actor).waitUntilVisible().getText());
    }
    private LaConfirmacionDeTransferencia() { }
}
