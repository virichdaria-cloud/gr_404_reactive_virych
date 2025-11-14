package ua.com.reactive.gr_404_reactive.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import ua.com.reactive.gr_404_reactive.entity.Client;

@RestController // Позначає клас як реактивний контролер (WebFlux Controller)
public class MyController {

    @GetMapping("/clients") // Обробляє GET-запити на /clients
    public Flux<Client> getClients() {
        // Створення та повернення реактивного потоку (Flux)
        Flux<Client> clients = Flux.just(
                        new Client(1L, "Vasya", "Pypkin", 18),
                        new Client(2L, "Iva", "Pypkina", 19),
                        new Client(3L, "Inna", "Pypkina", 20)
                )
                .skip(0)
                .take(2);

        return clients;
    }
}