package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPagos {
    public static final Target ENLACE = Target.the("Bill Pay").locatedBy("#leftPanel a[href='billpay.htm']");
    public static final Target NOMBRE = Target.the("beneficiario").locatedBy("//input[@name='payee.name']");
    public static final Target DIRECCION = Target.the("dirección del beneficiario").locatedBy("//input[@name='payee.address.street']");
    public static final Target CIUDAD = Target.the("ciudad del beneficiario").locatedBy("//input[@name='payee.address.city']");
    public static final Target ESTADO = Target.the("estado del beneficiario").locatedBy("//input[@name='payee.address.state']");
    public static final Target CODIGO_POSTAL = Target.the("código postal del beneficiario").locatedBy("//input[@name='payee.address.zipCode']");
    public static final Target TELEFONO = Target.the("teléfono del beneficiario").locatedBy("//input[@name='payee.phoneNumber']");
    public static final Target CUENTA = Target.the("cuenta del beneficiario").locatedBy("//input[@name='payee.accountNumber']");
    public static final Target VERIFICACION = Target.the("verificación de cuenta").locatedBy("//input[@name='verifyAccount']");
    public static final Target MONTO = Target.the("importe del pago").locatedBy("//input[@name='amount']");
    public static final Target ORIGEN = Target.the("cuenta que paga").locatedBy("//select[@name='fromAccountId']");
    public static final Target OPCION_ORIGEN = Target.the("cuenta principal {0} cargada").locatedBy("//select[@name='fromAccountId']/option[@value='{0}']");
    public static final Target ENVIAR = Target.the("Send Payment").locatedBy("//input[@value='Send Payment']");
    public static final Target TITULO = Target.the("título del pago").locatedBy("#billpayResult h1");
    public static final Target MENSAJE = Target.the("confirmación del pago").locatedBy("#billpayResult p:first-of-type");
    public static final Target ERROR_VERIFICACION = Target.the("error de verificación de cuenta").locatedBy("#validationModel-verifyAccount-mismatch");
    private PaginaPagos() { }
}
