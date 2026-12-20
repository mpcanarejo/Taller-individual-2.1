
package ec.edu.espe.pedidos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class PedidoControllerTest {

    @LocalServerPort
    private int puerto;

    private WebTestClient cliente;

    @BeforeEach
    void configurar() {
        cliente = WebTestClient.bindToServer()
                .baseUrl("http://localhost:" + puerto)
                .build();
    }

    @Test
    void testAprobadosHttp200() {

        cliente.get()
                .uri("/api/pedidos/aprobados")
                .exchange()
                .expectStatus().isOk()
                .expectBody()
                .jsonPath("$.length()").isEqualTo(3)
                .jsonPath("$[0].estado").isEqualTo("APROBADO")
                .jsonPath("$[1].total").isEqualTo(100.0)
                .jsonPath("$[2].estado").isEqualTo("APROBADO");
    }

    @Test
    void testPedidoInexistenteHttp404() {

        cliente.get()
                .uri("/api/pedidos/99")
                .exchange()
                .expectStatus().isNotFound();
    }
}
