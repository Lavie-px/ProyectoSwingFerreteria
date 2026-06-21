
package Controller;

public class Sesion {

    private static String tipoUsuario;
    private static String nombreReal;

    public void setTipoUsuario(String tipo) {
        tipoUsuario = tipo;
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setNombreReal(String nombre) {
        nombreReal = nombre;
    }

    public String getNombreReal() {
        return nombreReal;
    }
}

