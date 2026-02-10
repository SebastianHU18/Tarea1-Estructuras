package excepcionesTarea1;

public class UsuarioNoExisteExcepcion extends Exception {
    public UsuarioNoExisteExcepcion(String message) {
        super(message);
    }

    public UsuarioNoExisteExcepcion() {

    }
}
