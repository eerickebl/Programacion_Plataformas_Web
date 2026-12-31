package ec.edu.ups.carrito.dto;

import java.time.LocalDateTime;

/** Datos de un carrito junto con su cliente. */
public record CarritoRespuestaDTO(
        Long id,
        LocalDateTime fechaCreacion,
        ClienteRespuestaDTO cliente) {
}
