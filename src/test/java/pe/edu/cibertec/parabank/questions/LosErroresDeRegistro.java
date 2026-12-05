package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import java.util.Collection;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.ERRORES;

public class LosErroresDeRegistro {
    public static Question<Collection<String>> mostrados() {
        return Question.about("los errores del registro").answeredBy(actor ->
                ERRORES.resolveAllFor(actor).stream().map(elemento -> elemento.getText()).toList());
    }
    private LosErroresDeRegistro() { }
}
