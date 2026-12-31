package ec.edu.ups.carrito.dto;

/** Producto que se agrega a un carrito y su cantidad. */
public record DetalleCrearDTO(
        String codigoProducto,
        Integer cantidad) {
}
