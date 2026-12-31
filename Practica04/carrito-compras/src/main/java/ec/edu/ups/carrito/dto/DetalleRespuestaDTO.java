package ec.edu.ups.carrito.dto;

import java.math.BigDecimal;

/** Producto de un carrito con la cantidad seleccionada. */
public record DetalleRespuestaDTO(
        String codigo,
        String nombre,
        BigDecimal precioUnitario,
        Integer cantidad) {
}
