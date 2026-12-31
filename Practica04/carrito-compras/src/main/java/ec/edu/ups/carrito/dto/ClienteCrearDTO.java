package ec.edu.ups.carrito.dto;

/** Datos que se reciben para registrar un cliente. */
public record ClienteCrearDTO(
        String identificacion,
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}
