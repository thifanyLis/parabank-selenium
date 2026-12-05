package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.PRIMERA_CUENTA;

public class LaCuentaPrincipal {
    public static Question<String> delResumen() {
        return Question.about("el número de la cuenta principal").answeredBy(actor ->
                PRIMERA_CUENTA.resolveFor(actor).waitUntilVisible().getText());
    }
    private LaCuentaPrincipal() { }
}
