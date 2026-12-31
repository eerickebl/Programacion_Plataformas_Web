package ec.edu.ups.carrito.dto;

import java.time.LocalDateTime;

/** Formato comun de las respuestas de error. */
public record ErrorDTO(
        LocalDateTime fecha,
        int estado,
        String error,
        String mensaje,
        String ruta) {
}
