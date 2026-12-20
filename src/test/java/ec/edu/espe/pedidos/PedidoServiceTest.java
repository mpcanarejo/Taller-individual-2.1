
package ec.edu.espe.pedidos;

import ec.edu.espe.pedidos.model.Pedido;
import ec.edu.espe.pedidos.service.PedidoService;

import org.junit.jupiter.api.Test;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    @Test
    void testPedidosAprobados() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Flux<Pedido> resultado =
                service.obtenerAprobados();

        // Assert
        StepVerifier.create(resultado)
                .assertNext(p -> {
                    assertEquals(1L, p.getId());
                    assertEquals("APROBADO", p.getEstado());
                    assertTrue(p.getTotal() >= 100);
                })
                .assertNext(p -> {
                    assertEquals(2L, p.getId());
                    assertEquals("APROBADO", p.getEstado());
                    assertEquals(100.0, p.getTotal());
                })
                .assertNext(p -> {
                    assertEquals(3L, p.getId());
                    assertEquals("APROBADO", p.getEstado());
                    assertTrue(p.getTotal() >= 100);
                })
                .verifyComplete();
    }

    @Test
    void testExcluirPedidoPendiente() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Flux<Pedido> resultado =
                service.obtenerAprobados()
                        .filter(p -> p.getId().equals(5L));

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }

    @Test
    void testClientesOrdenadosSinDuplicados() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        List<String> resultado =
                service.obtenerClientesAprobados();

        // Assert
        assertEquals(
                List.of("MARCO CANAREJO", "PAUL CANAREJO"),
                resultado
        );
    }

    @Test
    void testPedidoInexistente() {

        // Arrange
        PedidoService service = new PedidoService();

        // Act
        Mono<Pedido> resultado =
                service.buscarPorId(99L);

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }
}
