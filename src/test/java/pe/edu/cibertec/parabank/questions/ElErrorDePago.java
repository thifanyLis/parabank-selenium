package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.ERROR_VERIFICACION;

public class ElErrorDePago {
    public static Question<String> mostrado() {
        return Question.about("el error de cuentas que no coinciden").answeredBy(actor ->
                ERROR_VERIFICACION.resolveFor(actor).waitUntilVisible().getText());
    }
    private ElErrorDePago() { }
}
