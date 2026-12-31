package ec.edu.ups.carrito.controlador;

import ec.edu.ups.carrito.dto.CarritoRespuestaDTO;
import ec.edu.ups.carrito.dto.ClienteActualizarDTO;
import ec.edu.ups.carrito.dto.ClienteCrearDTO;
import ec.edu.ups.carrito.dto.ClienteRespuestaDTO;
import ec.edu.ups.carrito.servicio.CarritoServicio;
import ec.edu.ups.carrito.servicio.ClienteServicio;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/clientes")
public class ClienteControlador {

    private final ClienteServicio clienteServicio;
    private final CarritoServicio carritoServicio;

    public ClienteControlador(ClienteServicio clienteServicio, CarritoServicio carritoServicio) {
        this.clienteServicio = clienteServicio;
        this.carritoServicio = carritoServicio;
    }

    @PostMapping
    public ResponseEntity<ClienteRespuestaDTO> registrar(@RequestBody ClienteCrearDTO dto) {
        ClienteRespuestaDTO creado = clienteServicio.registrar(dto);
        return ResponseEntity.created(URI.create("/api/clientes/" + creado.identificacion())).body(creado);
    }

    @PutMapping("/{identificacion}")
    public ClienteRespuestaDTO actualizar(@PathVariable String identificacion, @RequestBody ClienteActualizarDTO dto) {
        return clienteServicio.actualizar(identificacion, dto);
    }

    @GetMapping("/{identificacion}")
    public ClienteRespuestaDTO consultar(@PathVariable String identificacion) {
        return clienteServicio.consultar(identificacion);
    }

    @GetMapping
    public List<ClienteRespuestaDTO> listar() {
        return clienteServicio.listar();
    }

    @GetMapping("/buscar")
    public List<ClienteRespuestaDTO> buscar(@RequestParam String texto) {
        return clienteServicio.buscar(texto);
    }

    @GetMapping("/{identificacion}/carritos")
    public List<CarritoRespuestaDTO> listarCarritos(@PathVariable String identificacion) {
        return carritoServicio.listarPorCliente(identificacion);
    }
}
