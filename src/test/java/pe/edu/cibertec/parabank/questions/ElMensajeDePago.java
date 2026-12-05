package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.MENSAJE;

public class ElMensajeDePago {
    public static Question<String> mostrado() {
        return Question.about("la confirmación del pago").answeredBy(actor ->
                MENSAJE.resolveFor(actor).waitUntilVisible().getText());
    }
    private ElMensajeDePago() { }
}
