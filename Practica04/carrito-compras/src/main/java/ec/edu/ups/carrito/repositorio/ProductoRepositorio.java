package ec.edu.ups.carrito.repositorio;

import ec.edu.ups.carrito.modelo.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {

    Optional<Producto> findByCodigo(String codigo);

    boolean existsByCodigo(String codigo);

    @Query("""
            SELECT p FROM Producto p
            WHERE LOWER(p.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))
            ORDER BY p.nombre
            """)
    List<Producto> buscarPorNombre(@Param("nombre") String nombre);

    @Query("""
            SELECT p FROM Producto p
            WHERE p.precio BETWEEN :minimo AND :maximo
            ORDER BY p.precio
            """)
    List<Producto> buscarPorRangoDePrecio(@Param("minimo") BigDecimal minimo,
                                          @Param("maximo") BigDecimal maximo);
}
