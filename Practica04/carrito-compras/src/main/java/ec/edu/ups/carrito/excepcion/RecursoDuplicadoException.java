package ec.edu.ups.carrito.excepcion;

/** Se lanza cuando ya existe un registro con la misma clave (HTTP 409). */
public class RecursoDuplicadoException extends RuntimeException {

    public RecursoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
