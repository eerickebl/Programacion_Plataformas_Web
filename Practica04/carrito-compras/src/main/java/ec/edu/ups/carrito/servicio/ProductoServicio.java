package ec.edu.ups.carrito.servicio;

import ec.edu.ups.carrito.dto.ProductoActualizarDTO;
import ec.edu.ups.carrito.dto.ProductoCrearDTO;
import ec.edu.ups.carrito.dto.ProductoRespuestaDTO;
import ec.edu.ups.carrito.excepcion.RecursoDuplicadoException;
import ec.edu.ups.carrito.excepcion.RecursoNoEncontradoException;
import ec.edu.ups.carrito.modelo.Producto;
import ec.edu.ups.carrito.repositorio.ProductoRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductoServicio {

    private final ProductoRepositorio productoRepositorio;

    // Inyeccion de dependencias por constructor
    public ProductoServicio(ProductoRepositorio productoRepositorio) {
        this.productoRepositorio = productoRepositorio;
    }

    @Transactional
    public ProductoRespuestaDTO registrar(ProductoCrearDTO dto) {
        if (productoRepositorio.existsByCodigo(dto.codigo())) {
            throw new RecursoDuplicadoException("Ya existe un producto con codigo " + dto.codigo());
        }
        Producto producto = new Producto();
        producto.setCodigo(dto.codigo());
        producto.setNombre(dto.nombre());
        producto.setDescripcion(dto.descripcion());
        producto.setPrecio(dto.precio());
        producto.setCantidadDisponible(dto.cantidadDisponible());
        return aDTO(productoRepositorio.save(producto));
    }

    @Transactional
    public ProductoRespuestaDTO actualizar(String codigo, ProductoActualizarDTO dto) {
        Producto producto = obtenerEntidad(codigo);
        producto.setNombre(dto.nombre());
        producto.setDescripcion(dto.descripcion());
        producto.setPrecio(dto.precio());
        producto.setCantidadDisponible(dto.cantidadDisponible());
        return aDTO(productoRepositorio.save(producto));
    }

    public ProductoRespuestaDTO consultar(String codigo) {
        return aDTO(obtenerEntidad(codigo));
    }

    public List<ProductoRespuestaDTO> listar() {
        return productoRepositorio.findAll().stream().map(this::aDTO).toList();
    }

    public List<ProductoRespuestaDTO> buscarPorNombre(String nombre) {
        return productoRepositorio.buscarPorNombre(nombre).stream().map(this::aDTO).toList();
    }

    public List<ProductoRespuestaDTO> buscarPorRangoDePrecio(BigDecimal minimo, BigDecimal maximo) {
        return productoRepositorio.buscarPorRangoDePrecio(minimo, maximo).stream().map(this::aDTO).toList();
    }

    // El metodo siguiente tambien lo usa CarritoServicio (mismo paquete)
    Producto obtenerEntidad(String codigo) {
        return productoRepositorio.findByCodigo(codigo)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un producto con codigo " + codigo));
    }

    ProductoRespuestaDTO aDTO(Producto producto) {
        return new ProductoRespuestaDTO(producto.getId(),
                producto.getCodigo(),
                producto.getNombre(),
                producto.getDescripcion(),
                producto.getPrecio(),
                producto.getCantidadDisponible());
    }
}
