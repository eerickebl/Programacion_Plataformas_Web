package ec.edu.ups.carrito.repositorio;

import ec.edu.ups.carrito.modelo.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface CarritoRepositorio extends JpaRepository<Carrito, Long> {

    // JOIN FETCH trae el cliente en la misma consulta y evita una consulta extra por carrito
    @Query("SELECT c FROM Carrito c JOIN FETCH c.cliente ORDER BY c.id")
    List<Carrito> listarConCliente();

    @Query("SELECT c FROM Carrito c JOIN FETCH c.cliente WHERE c.id = :id")
    Optional<Carrito> buscarPorIdConCliente(@Param("id") Long id);

    @Query("""
            SELECT c FROM Carrito c JOIN FETCH c.cliente cl
            WHERE cl.identificacion = :identificacion
            ORDER BY c.id
            """)
    List<Carrito> buscarPorCliente(@Param("identificacion") String identificacion);
}
