package ec.edu.ups.carrito.servicio;

import ec.edu.ups.carrito.dto.CarritoCrearDTO;
import ec.edu.ups.carrito.dto.CarritoRespuestaDTO;
import ec.edu.ups.carrito.dto.DetalleActualizarDTO;
import ec.edu.ups.carrito.dto.DetalleCrearDTO;
import ec.edu.ups.carrito.dto.DetalleRespuestaDTO;
import ec.edu.ups.carrito.excepcion.RecursoDuplicadoException;
import ec.edu.ups.carrito.excepcion.RecursoNoEncontradoException;
import ec.edu.ups.carrito.modelo.Carrito;
import ec.edu.ups.carrito.modelo.DetalleCarrito;
import ec.edu.ups.carrito.modelo.Producto;
import ec.edu.ups.carrito.repositorio.CarritoRepositorio;
import ec.edu.ups.carrito.repositorio.DetalleCarritoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class CarritoServicio {

    private final CarritoRepositorio carritoRepositorio;
    private final DetalleCarritoRepositorio detalleRepositorio;
    private final ClienteServicio clienteServicio;
    private final ProductoServicio productoServicio;

    public CarritoServicio(CarritoRepositorio carritoRepositorio,
                           DetalleCarritoRepositorio detalleRepositorio,
                           ClienteServicio clienteServicio,
                           ProductoServicio productoServicio) {
        this.carritoRepositorio = carritoRepositorio;
        this.detalleRepositorio = detalleRepositorio;
        this.clienteServicio = clienteServicio;
        this.productoServicio = productoServicio;
    }

    @Transactional
    public CarritoRespuestaDTO crear(CarritoCrearDTO dto) {
        Carrito carrito = new Carrito();
        carrito.setCliente(clienteServicio.obtenerEntidad(dto.identificacionCliente()));
        // La fecha la pone el servidor, no quien hace la peticion
        carrito.setFechaCreacion(LocalDateTime.now().truncatedTo(ChronoUnit.SECONDS));
        return aDTO(carritoRepositorio.save(carrito));
    }

    public List<CarritoRespuestaDTO> listar() {
        return carritoRepositorio.listarConCliente().stream().map(this::aDTO).toList();
    }

    public List<CarritoRespuestaDTO> listarPorCliente(String identificacion) {
        // Si el cliente no existe responde 404; si existe y no tiene carritos, lista vacia
        clienteServicio.obtenerEntidad(identificacion);
        return carritoRepositorio.buscarPorCliente(identificacion).stream().map(this::aDTO).toList();
    }

    public CarritoRespuestaDTO consultar(Long id) {
        return aDTO(obtenerEntidad(id));
    }

    @Transactional
    public DetalleRespuestaDTO agregarProducto(Long carritoId, DetalleCrearDTO dto) {
        Carrito carrito = obtenerEntidad(carritoId);
        Producto producto = productoServicio.obtenerEntidad(dto.codigoProducto());
        if (detalleRepositorio.buscarPorCarritoYProducto(carritoId, dto.codigoProducto()).isPresent()) {
            throw new RecursoDuplicadoException("El producto " + dto.codigoProducto()
                    + " ya esta en el carrito " + carritoId + "; actualice su cantidad");
        }
        DetalleCarrito detalle = new DetalleCarrito();
        detalle.setCarrito(carrito);
        detalle.setProducto(producto);
        detalle.setCantidad(dto.cantidad());
        return aDTO(detalleRepositorio.save(detalle));
    }

    @Transactional
    public DetalleRespuestaDTO actualizarCantidad(Long carritoId, String codigo, DetalleActualizarDTO dto) {
        obtenerEntidad(carritoId);
        DetalleCarrito detalle = detalleRepositorio.buscarPorCarritoYProducto(carritoId, codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El producto " + codigo + " no esta en el carrito " + carritoId));
        detalle.setCantidad(dto.cantidad());
        return aDTO(detalleRepositorio.save(detalle));
    }

    public List<DetalleRespuestaDTO> listarProductos(Long carritoId) {
        obtenerEntidad(carritoId);
        return detalleRepositorio.buscarPorCarrito(carritoId).stream().map(this::aDTO).toList();
    }

    private Carrito obtenerEntidad(Long id) {
        return carritoRepositorio.buscarPorIdConCliente(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe un carrito con id " + id));
    }

    private CarritoRespuestaDTO aDTO(Carrito carrito) {
        return new CarritoRespuestaDTO(carrito.getId(), carrito.getFechaCreacion(),
                clienteServicio.aDTO(carrito.getCliente()));
    }

    private DetalleRespuestaDTO aDTO(DetalleCarrito detalle) {
        Producto producto = detalle.getProducto();
        return new DetalleRespuestaDTO(producto.getCodigo(), producto.getNombre(),
                producto.getPrecio(), detalle.getCantidad());
    }
}
