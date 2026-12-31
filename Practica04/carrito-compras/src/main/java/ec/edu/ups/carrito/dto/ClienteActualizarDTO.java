package ec.edu.ups.carrito.dto;

/** Datos modificables de un cliente. La identificacion va en la URL y no cambia. */
public record ClienteActualizarDTO(
        String nombres,
        String apellidos,
        String correo,
        String direccion,
        String telefono) {
}
