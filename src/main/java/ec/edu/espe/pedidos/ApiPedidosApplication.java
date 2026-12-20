package ec.edu.espe.pedidos;

import ec.edu.espe.pedidos.service.PedidoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class ApiPedidosApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                ApiPedidosApplication.class, args
        );
    }

    @Bean
    public CommandLineRunner mostrarDatos(
            PedidoService service) {

        return args -> service.mostrarInformacion();
    }
}
