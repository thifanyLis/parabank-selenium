package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import java.math.BigDecimal;
import pe.edu.cibertec.parabank.utils.Importes;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaCuentas.SALDO;

public class ElSaldo {
    public static Question<BigDecimal> deLaCuenta(String cuenta) {
        return Question.about("el saldo de la cuenta " + cuenta).answeredBy(actor ->
                Importes.valor(SALDO.of(cuenta).resolveFor(actor).waitUntilVisible().getText()));
    }
    private ElSaldo() { }
}
