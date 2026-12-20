
package ec.edu.espe.pedidos.controller;

import ec.edu.espe.pedidos.model.Pedido;
import ec.edu.espe.pedidos.service.PedidoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final PedidoService service;

    // Inyeccion de dependencias por constructor
    public PedidoController(PedidoService service) {
        this.service = service;
    }

    // Listar todos los pedidos
    @GetMapping
    public Flux<Pedido> listar() {
        return service.obtenerTodos();
    }

    // Listar pedidos aprobados
    @GetMapping("/aprobados")
    public Flux<Pedido> aprobados() {
        return service.obtenerAprobados();
    }

    // Buscar pedido por ID
    @GetMapping("/{id}")
    public Mono<Pedido> buscar(@PathVariable("id") Long id) {
        return service.buscarPorId(id)
                .switchIfEmpty(
                        Mono.error(new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Pedido no encontrado"
                        ))
                );
    }

    // Eventos SSE
    @GetMapping(
            value = "/eventos",
            produces = MediaType.TEXT_EVENT_STREAM_VALUE
    )
    public Flux<String> eventos() {
        return service.obtenerEventos();
    }
}

