package ec.edu.ups.carrito;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.ResultActions;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@Transactional
class CarritoComprasApplicationTests {

    @Autowired
    private MockMvc mvc;

    @Test
    void cambiarLaCantidadEnUnCarritoNoAfectaAlOtro() throws Exception {
        crearCliente("0100000001").andExpect(status().isCreated());
        crearProducto("X1", "10.50").andExpect(status().isCreated());
        String carritoA = crearCarrito("0100000001");
        String carritoB = crearCarrito("0100000001");
        enviarPost(carritoA + "/productos", "{\"codigoProducto\":\"X1\",\"cantidad\":2}").andExpect(status().isCreated());
        enviarPost(carritoB + "/productos", "{\"codigoProducto\":\"X1\",\"cantidad\":3}").andExpect(status().isCreated());

        mvc.perform(put(carritoA + "/productos/X1").contentType(MediaType.APPLICATION_JSON)
                .content("{\"cantidad\":9}")).andExpect(status().isOk());

        mvc.perform(get(carritoA + "/productos")).andExpect(jsonPath("$[0].cantidad").value(9));
        mvc.perform(get(carritoB + "/productos")).andExpect(jsonPath("$[0].cantidad").value(3));
    }

    @Test
    void agregarDosVecesElMismoProductoDevuelve409() throws Exception {
        crearCliente("0100000001");
        crearProducto("X1", "10.50");
        String carrito = crearCarrito("0100000001");
        String cuerpo = "{\"codigoProducto\":\"X1\",\"cantidad\":2}";
        enviarPost(carrito + "/productos", cuerpo).andExpect(status().isCreated());
        enviarPost(carrito + "/productos", cuerpo).andExpect(status().isConflict());
    }

    @Test
    void clienteDuplicadoDevuelve409() throws Exception {
        crearCliente("0100000001").andExpect(status().isCreated());
        crearCliente("0100000001").andExpect(status().isConflict());
    }

    @Test
    void recursosInexistentesDevuelven404() throws Exception {
        mvc.perform(get("/api/clientes/nada")).andExpect(status().isNotFound());
        mvc.perform(get("/api/clientes/nada/carritos")).andExpect(status().isNotFound());
        mvc.perform(get("/api/productos/nada")).andExpect(status().isNotFound());
        mvc.perform(get("/api/carritos/999999")).andExpect(status().isNotFound());
        mvc.perform(get("/api/carritos/999999/productos")).andExpect(status().isNotFound());
    }

    @Test
    void elRangoDePrecioIncluyeLosLimites() throws Exception {
        crearProducto("X1", "10.00");
        crearProducto("X2", "20.00");
        crearProducto("X3", "20.01");
        mvc.perform(get("/api/productos/precio?minimo=10&maximo=20"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }

    private ResultActions enviarPost(String url, String json) throws Exception {
        return mvc.perform(post(url).contentType(MediaType.APPLICATION_JSON).content(json));
    }

    private ResultActions crearCliente(String identificacion) throws Exception {
        return enviarPost("/api/clientes", "{\"identificacion\":\"" + identificacion
                + "\",\"nombres\":\"Ana\",\"apellidos\":\"Prueba\"}");
    }

    private ResultActions crearProducto(String codigo, String precio) throws Exception {
        return enviarPost("/api/productos", "{\"codigo\":\"" + codigo
                + "\",\"nombre\":\"Producto\",\"precio\":" + precio + ",\"cantidadDisponible\":5}");
    }

    private String crearCarrito(String identificacion) throws Exception {
        return enviarPost("/api/carritos", "{\"identificacionCliente\":\"" + identificacion + "\"}")
                .andExpect(status().isCreated())
                .andExpect(header().exists("Location"))
                .andReturn().getResponse().getHeader("Location");
    }
}
