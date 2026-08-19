import org.example.Cliente;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ClienteTest {
    private Cliente cliente;

    @BeforeEach
    void configurar() {
        cliente = new Cliente();
    }

    @Test
    void clienteDeveEstarAtivo() {
        assertEquals(true, cliente.isAtivo());
    }
}
