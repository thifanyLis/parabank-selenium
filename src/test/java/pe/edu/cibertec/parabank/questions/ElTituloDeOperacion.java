package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

public class ElTituloDeOperacion {
    public static Question<String> en(Target titulo) {
        return Question.about("el título de la operación").answeredBy(actor ->
                titulo.resolveFor(actor).waitUntilVisible().getText());
    }
    private ElTituloDeOperacion() { }
}
