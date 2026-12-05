package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Scroll;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;
import static net.serenitybdd.screenplay.Tasks.instrumented;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagos.*;

public class PagarServicio implements Task {
    private final Beneficiario beneficiario;
    public PagarServicio(Beneficiario beneficiario) { this.beneficiario = beneficiario; }
    public static PagarServicio conLosDatos(Beneficiario beneficiario) {
        return instrumented(PagarServicio.class, beneficiario);
    }
    @Override
    @Step("{0} completa y envía el pago de servicio")
    public <T extends Actor> void performAs(T actor) {
        String principal = actor.recall(ClavesMemoria.CUENTA_PRINCIPAL);
        actor.attemptsTo(Click.on(ENLACE),
                WaitUntil.the(OPCION_ORIGEN.of(principal), isPresent()).forNoMoreThan(15).seconds(),
                en(NOMBRE, beneficiario.nombre()), en(DIRECCION, beneficiario.direccion()),
                en(CIUDAD, beneficiario.ciudad()), en(ESTADO, beneficiario.estado()),
                en(CODIGO_POSTAL, beneficiario.codigoPostal()), en(TELEFONO, beneficiario.telefono()),
                en(CUENTA, beneficiario.cuenta()), en(VERIFICACION, beneficiario.verificacion()),
                en(MONTO, beneficiario.monto()), SelectFromOptions.byValue(principal).from(ORIGEN),
                Scroll.to(ENVIAR).andAlignToBottom(), Click.on(ENVIAR));
    }
}
