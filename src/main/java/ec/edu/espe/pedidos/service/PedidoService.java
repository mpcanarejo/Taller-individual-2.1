
package ec.edu.espe.pedidos.service;

import ec.edu.espe.pedidos.model.Pedido;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Service
public class PedidoService {

    // Pedidos almacenados en memoria
    private final List<Pedido> pedidos = List.of(
            new Pedido(1L, "Marco Canarejo", 150, "APROBADO"),
            new Pedido(2L, "Paul Canarejo", 100, "APROBADO"),
            new Pedido(3L, "Marco Canarejo", 200, "APROBADO"),
            new Pedido(4L, "Paula Canarejo", 80, "PENDIENTE"),
            new Pedido(5L, "Ana Flores", 180, "PENDIENTE"),
            new Pedido(6L, "Maria Flores", 50, "PENDIENTE")
    );

    // Programcion Funcional

    private final Predicate<Pedido> esAprobado =
            p -> p.getEstado().equals("APROBADO")
                    && p.getTotal() >= 100;

    private final Function<Pedido, String> nombreMayuscula =
            p -> p.getCliente().toUpperCase(Locale.ROOT);

    private final Consumer<Pedido> mostrarResumen =
            p -> System.out.println(
                    p.getCliente() + " - $" + p.getTotal()
            );

    private final Supplier<String> mensajeEstado =
            () -> "Servicio de pedidos disponible";

    // Streams API
    public List<String> obtenerClientesAprobados() {
        return pedidos.stream()
                .filter(esAprobado)
                .map(nombreMayuscula)
                .distinct()
                .sorted()
                .toList();
    }

    // Mostrarmos informacion en la consola
    public void mostrarInformacion() {
        System.out.println(mensajeEstado.get());

        pedidos.stream()
                .filter(esAprobado)
                .forEach(mostrarResumen);

        System.out.println(
                "Clientes: " + obtenerClientesAprobados()
        );
    }

    // Programacion Reactiva

    // Obtener todos los pedidos
    public Flux<Pedido> obtenerTodos() {
        return Flux.fromIterable(pedidos);
    }

    // Obtener pedidos aprobados
    public Flux<Pedido> obtenerAprobados() {
        return obtenerTodos()
                .filter(esAprobado);
    }

    // Buscar un pedido por ID
    public Mono<Pedido> buscarPorId(Long id) {
        return obtenerTodos()
                .filter(p -> p.getId().equals(id))
                .next();
    }

    // Generar eventos
    public Flux<String> obtenerEventos() {
        return obtenerTodos()
                .map(p -> "Pedido " + p.getId()
                        + " - " + p.getEstado())
                .delayElements(Duration.ofSeconds(1));
    }
}
