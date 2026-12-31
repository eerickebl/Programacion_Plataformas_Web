package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

/** Datos de un producto que devuelve la API. */
public record ProductoRespuestaDTO(
        Long id,
        String codigo,
        String nombre,
        String descripcion,
        BigDecimal precio,
        Integer cantidadDisponible) {
}
