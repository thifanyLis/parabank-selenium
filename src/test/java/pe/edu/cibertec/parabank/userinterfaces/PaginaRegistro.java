package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target NOMBRE = Target.the("nombre").located(By.id("customer.firstName"));
    public static final Target APELLIDO = Target.the("apellido").located(By.id("customer.lastName"));
    public static final Target DIRECCION = Target.the("dirección").located(By.id("customer.address.street"));
    public static final Target CIUDAD = Target.the("ciudad").located(By.id("customer.address.city"));
    public static final Target ESTADO = Target.the("estado").located(By.id("customer.address.state"));
    public static final Target CODIGO_POSTAL = Target.the("código postal").located(By.id("customer.address.zipCode"));
    public static final Target TELEFONO = Target.the("teléfono").located(By.id("customer.phoneNumber"));
    public static final Target SSN = Target.the("seguro social").located(By.id("customer.ssn"));
    public static final Target USUARIO = Target.the("usuario").located(By.id("customer.username"));
    public static final Target CLAVE = Target.the("contraseña").located(By.id("customer.password"));
    public static final Target CONFIRMACION = Target.the("confirmación").located(By.id("repeatedPassword"));
    public static final Target REGISTRAR = Target.the("botón Register").locatedBy("#customerForm input[type='submit']");
    public static final Target MENSAJE = Target.the("confirmación del registro").locatedBy("#rightPanel > p");
    public static final Target ERRORES = Target.the("errores del registro").locatedBy("#customerForm .error");

    private PaginaRegistro() {
    }
}
