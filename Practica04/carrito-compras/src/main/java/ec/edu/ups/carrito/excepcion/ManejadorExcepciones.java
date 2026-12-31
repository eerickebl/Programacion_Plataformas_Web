package ec.edu.ups.carrito.excepcion;

import ec.edu.ups.carrito.dto.ErrorDTO;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

/** Convierte las excepciones de la aplicacion en respuestas HTTP con un mismo formato. */
@RestControllerAdvice
public class ManejadorExcepciones {

    @ExceptionHandler(RecursoNoEncontradoException.class)
    public ResponseEntity<ErrorDTO> noEncontrado(RecursoNoEncontradoException ex, HttpServletRequest peticion) {
        return construir(HttpStatus.NOT_FOUND, ex.getMessage(), peticion);
    }

    @ExceptionHandler(RecursoDuplicadoException.class)
    public ResponseEntity<ErrorDTO> duplicado(RecursoDuplicadoException ex, HttpServletRequest peticion) {
        return construir(HttpStatus.CONFLICT, ex.getMessage(), peticion);
    }

    // Restricciones de la base de datos: campos obligatorios vacios, valores repetidos, etc.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<ErrorDTO> integridad(DataIntegrityViolationException ex, HttpServletRequest peticion) {
        return construir(HttpStatus.CONFLICT, "Los datos no cumplen las restricciones de la base de datos", peticion);
    }

    private ResponseEntity<ErrorDTO> construir(HttpStatus estado, String mensaje, HttpServletRequest peticion) {
        ErrorDTO error = new ErrorDTO(LocalDateTime.now(), estado.value(), estado.getReasonPhrase(),
                mensaje, peticion.getRequestURI());
        return ResponseEntity.status(estado).body(error);
    }
}
