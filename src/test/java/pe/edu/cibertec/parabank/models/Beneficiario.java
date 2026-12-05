package pe.edu.cibertec.parabank.models;

public record Beneficiario(String nombre, String direccion, String ciudad, String estado,
                           String codigoPostal, String telefono, String cuenta,
                           String verificacion, String monto) {
}
