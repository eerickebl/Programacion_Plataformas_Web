package ec.edu.ups.carrito.controlador;

import ec.edu.ups.carrito.dto.CarritoCrearDTO;
import ec.edu.ups.carrito.dto.CarritoRespuestaDTO;
import ec.edu.ups.carrito.dto.DetalleActualizarDTO;
import ec.edu.ups.carrito.dto.DetalleCrearDTO;
import ec.edu.ups.carrito.dto.DetalleRespuestaDTO;
import ec.edu.ups.carrito.servicio.CarritoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/carritos")
public class CarritoControlador {

    private final CarritoServicio carritoServicio;

    public CarritoControlador(CarritoServicio carritoServicio) {
        this.carritoServicio = carritoServicio;
    }

    @PostMapping
    public ResponseEntity<CarritoRespuestaDTO> crear(@RequestBody CarritoCrearDTO dto) {
        CarritoRespuestaDTO creado = carritoServicio.crear(dto);
        return ResponseEntity.created(URI.create("/api/carritos/" + creado.id())).body(creado);
    }

    @GetMapping
    public List<CarritoRespuestaDTO> listar() {
        return carritoServicio.listar();
    }

    @GetMapping("/{id}")
    public CarritoRespuestaDTO consultar(@PathVariable Long id) {
        return carritoServicio.consultar(id);
    }

    @PostMapping("/{id}/productos")
    public ResponseEntity<DetalleRespuestaDTO> agregarProducto(@PathVariable Long id,
                                                               @RequestBody DetalleCrearDTO dto) {
        DetalleRespuestaDTO agregado = carritoServicio.agregarProducto(id, dto);
        return ResponseEntity.created(URI.create("/api/carritos/" + id + "/productos")).body(agregado);
    }

    @PutMapping("/{id}/productos/{codigo}")
    public DetalleRespuestaDTO actualizarCantidad(@PathVariable Long id, @PathVariable String codigo,
                                                  @RequestBody DetalleActualizarDTO dto) {
        return carritoServicio.actualizarCantidad(id, codigo, dto);
    }

    @GetMapping("/{id}/productos")
    public List<DetalleRespuestaDTO> listarProductos(@PathVariable Long id) {
        return carritoServicio.listarProductos(id);
    }
}
