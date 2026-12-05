package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Importes {
    public static BigDecimal valor(String texto) {
        return new BigDecimal(texto.replace("$", "").replace(",", "").trim()).setScale(2, RoundingMode.UNNECESSARY);
    }
    public static String enDolares(String texto) {
        return "$" + valor(texto).toPlainString();
    }
    private Importes() { }
}
