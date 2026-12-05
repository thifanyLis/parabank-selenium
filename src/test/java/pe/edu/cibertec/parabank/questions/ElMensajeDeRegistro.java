package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE;

public class ElMensajeDeRegistro {
    public static Question<String> mostrado() {
        return Question.about("el mensaje de registro")
                .answeredBy(actor -> MENSAJE.resolveFor(actor).waitUntilVisible().getText());
    }
    private ElMensajeDeRegistro() { }
}
