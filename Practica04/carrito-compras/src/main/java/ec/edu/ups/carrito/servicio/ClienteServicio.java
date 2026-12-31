package ec.edu.ups.carrito.servicio;

import ec.edu.ups.carrito.dto.ClienteActualizarDTO;
import ec.edu.ups.carrito.dto.ClienteCrearDTO;
import ec.edu.ups.carrito.dto.ClienteRespuestaDTO;
import ec.edu.ups.carrito.excepcion.RecursoDuplicadoException;
import ec.edu.ups.carrito.excepcion.RecursoNoEncontradoException;
import ec.edu.ups.carrito.modelo.Cliente;
import ec.edu.ups.carrito.repositorio.ClienteRepositorio;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ClienteServicio {

    private final ClienteRepositorio clienteRepositorio;

    // Inyeccion de dependencias por constructor
    public ClienteServicio(ClienteRepositorio clienteRepositorio) {
        this.clienteRepositorio = clienteRepositorio;
    }

    @Transactional
    public ClienteRespuestaDTO registrar(ClienteCrearDTO dto) {
        if (clienteRepositorio.existsByIdentificacion(dto.identificacion())) {
            throw new RecursoDuplicadoException("Ya existe un cliente con identificacion " + dto.identificacion());
        }
        Cliente cliente = new Cliente();
        cliente.setIdentificacion(dto.identificacion());
        cliente.setNombres(dto.nombres());
        cliente.setApellidos(dto.apellidos());
        cliente.setCorreo(dto.correo());
        cliente.setDireccion(dto.direccion());
        cliente.setTelefono(dto.telefono());
        return aDTO(clienteRepositorio.save(cliente));
    }

    @Transactional
    public ClienteRespuestaDTO actualizar(String identificacion, ClienteActualizarDTO dto) {
        Cliente cliente = obtenerEntidad(identificacion);
        cliente.setNombres(dto.nombres());
        cliente.setApellidos(dto.apellidos());
        cliente.setCorreo(dto.correo());
        cliente.setDireccion(dto.direccion());
        cliente.setTelefono(dto.telefono());
        return aDTO(clienteRepositorio.save(cliente));
    }

    public ClienteRespuestaDTO consultar(String identificacion) {
        return aDTO(obtenerEntidad(identificacion));
    }

    public List<ClienteRespuestaDTO> listar() {
        return clienteRepositorio.findAll().stream().map(this::aDTO).toList();
    }

    public List<ClienteRespuestaDTO> buscar(String texto) {
        return clienteRepositorio.buscarPorNombresOApellidos(texto).stream().map(this::aDTO).toList();
    }

    // Los dos metodos siguientes tambien los usa CarritoServicio (mismo paquete)
    Cliente obtenerEntidad(String identificacion) {
        return clienteRepositorio.findByIdentificacion(identificacion)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No existe un cliente con identificacion " + identificacion));
    }

    ClienteRespuestaDTO aDTO(Cliente cliente) {
        return new ClienteRespuestaDTO(cliente.getId(),
                cliente.getIdentificacion(),
                cliente.getNombres(),
                cliente.getApellidos(),
                cliente.getCorreo(),
                cliente.getDireccion(),
                cliente.getTelefono());
    }
}
