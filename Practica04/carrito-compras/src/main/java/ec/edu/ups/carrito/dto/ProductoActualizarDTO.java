package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

/** Datos modificables de un producto. El codigo va en la URL y no cambia. */
public record ProductoActualizarDTO(
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer cantidadDisponible) {
}
