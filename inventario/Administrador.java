package inventario;

public class Administrador {
    private final String usuario;
    private final String contrasena;

    public Administrador(String usuario, String contrasena) {
        this.usuario = usuario;
        this.contrasena = contrasena;
    }

    public boolean autenticar(String usuarioIngresado, String contrasenaIngresada) {
        return this.usuario.equals(usuarioIngresado) && 
               this.contrasena.equals(contrasenaIngresada);
    }

    public String getUsuario() {
        return usuario;
    }
}