package ec.edu.ups.carrito.controlador;

import ec.edu.ups.carrito.dto.ProductoActualizarDTO;
import ec.edu.ups.carrito.dto.ProductoCrearDTO;
import ec.edu.ups.carrito.dto.ProductoRespuestaDTO;
import ec.edu.ups.carrito.servicio.ProductoServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoControlador {

    private final ProductoServicio productoServicio;

    public ProductoControlador(ProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }

    @PostMapping
    public ResponseEntity<ProductoRespuestaDTO> registrar(@RequestBody ProductoCrearDTO dto) {
        ProductoRespuestaDTO creado = productoServicio.registrar(dto);
        return ResponseEntity.created(URI.create("/api/productos/" + creado.codigo())).body(creado);
    }

    @PutMapping("/{codigo}")
    public ProductoRespuestaDTO actualizar(@PathVariable String codigo, @RequestBody ProductoActualizarDTO dto) {
        return productoServicio.actualizar(codigo, dto);
    }

    @GetMapping("/{codigo}")
    public ProductoRespuestaDTO consultar(@PathVariable String codigo) {
        return productoServicio.consultar(codigo);
    }

    @GetMapping
    public List<ProductoRespuestaDTO> listar() {
        return productoServicio.listar();
    }

    @GetMapping("/buscar")
    public List<ProductoRespuestaDTO> buscar(@RequestParam String nombre) {
        return productoServicio.buscarPorNombre(nombre);
    }

    @GetMapping("/precio")
    public List<ProductoRespuestaDTO> buscarPorPrecio(@RequestParam BigDecimal minimo,
                                                      @RequestParam BigDecimal maximo) {
        return productoServicio.buscarPorRangoDePrecio(minimo, maximo);
    }
}
