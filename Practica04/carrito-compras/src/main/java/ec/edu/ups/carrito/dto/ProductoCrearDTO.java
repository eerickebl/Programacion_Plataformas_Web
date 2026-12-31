package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

/** Datos que se reciben para registrar un producto. */
public record ProductoCrearDTO(
        String codigo,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer cantidadDisponible) {
}
