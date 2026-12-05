package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaCuentas {
    public static final Target RESUMEN = Target.the("Accounts Overview").locatedBy("#leftPanel a[href='overview.htm']");
    public static final Target ABRIR_CUENTA = Target.the("Open New Account").locatedBy("#leftPanel a[href='openaccount.htm']");
    public static final Target TRANSFERIR = Target.the("Transfer Funds").locatedBy("#leftPanel a[href='transfer.htm']");
    public static final Target PRIMERA_CUENTA = Target.the("cuenta principal del resumen").locatedBy("#accountTable tbody tr:first-child a");
    public static final Target TIPO = Target.the("tipo de cuenta").locatedBy("#type");
    public static final Target ORIGEN_APERTURA = Target.the("cuenta para financiar la apertura").locatedBy("#fromAccountId");
    public static final Target OPCION_ORIGEN = Target.the("cuentas cargadas").locatedBy("#fromAccountId option");
    public static final Target CONFIRMAR_APERTURA = Target.the("botón Open New Account").locatedBy("//input[@value='Open New Account']");
    public static final Target NUEVA_CUENTA = Target.the("New account number").locatedBy("#newAccountId");
    public static final Target MONTO = Target.the("importe de transferencia").locatedBy("#amount");
    public static final Target ORIGEN = Target.the("cuenta de origen").locatedBy("#fromAccountId");
    public static final Target DESTINO = Target.the("cuenta de destino").locatedBy("#toAccountId");
    public static final Target OPCION_DESTINO = Target.the("cuenta destino {0} cargada").locatedBy("#toAccountId option[value='{0}']");
    public static final Target CONFIRMAR_TRANSFERENCIA = Target.the("botón Transfer").locatedBy("//input[@value='Transfer']");
    public static final Target TITULO_APERTURA = Target.the("título de apertura").locatedBy("#openAccountResult h1");
    public static final Target TITULO_TRANSFERENCIA = Target.the("título de transferencia").locatedBy("#showResult h1");
    public static final Target MENSAJE_TRANSFERENCIA = Target.the("detalle de transferencia").locatedBy("#showResult p:first-of-type");
    public static final Target SALDO = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//tr[td/a[normalize-space()='{0}']]/td[2]");
    private PaginaCuentas() { }
}
