package ec.edu.ups.carrito.repositorio;

import ec.edu.ups.carrito.modelo.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositorio extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByIdentificacion(String identificacion);

    boolean existsByIdentificacion(String identificacion);

    @Query("""
            SELECT c FROM Cliente c
            WHERE LOWER(c.nombres) LIKE LOWER(CONCAT('%', :texto, '%'))
               OR LOWER(c.apellidos) LIKE LOWER(CONCAT('%', :texto, '%'))
            ORDER BY c.apellidos, c.nombres
            """)
    List<Cliente> buscarPorNombresOApellidos(@Param("texto") String texto);
}
