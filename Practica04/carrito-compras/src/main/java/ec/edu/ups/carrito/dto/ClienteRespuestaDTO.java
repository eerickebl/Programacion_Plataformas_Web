package ec.edu.ups.carrito.dto;

/** Datos de un cliente que devuelve la API. */
public record ClienteRespuestaDTO(
        Long id,
        String identificacion,
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}
