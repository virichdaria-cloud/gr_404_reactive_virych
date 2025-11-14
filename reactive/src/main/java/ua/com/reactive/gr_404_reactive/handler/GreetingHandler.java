package ua.com.reactive.gr_404_reactive.handler;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.BodyInserters;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import ua.com.reactive.gr_404_reactive.entity.Client;
import ua.com.reactive.gr_404_reactive.entity.Greeting;

@Component
public class GreetingHandler {

    public Mono<ServerResponse> hello(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(BodyInserters.fromValue(new Greeting("Hello, Spring")));
    }

    public Mono<ServerResponse> home(ServerRequest request) {
        return ServerResponse
                .ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(BodyInserters.fromValue("Main page!"));
    }

    public Mono<ServerResponse> getClients(ServerRequest request) {

        // Отримання параметру 'start' з запиту
        String start = request
                .queryParam("start")
                .orElse("0");


        // Створення реактивного потоку (Flux) тестових даних та застосування операторів
        Flux<Client> clients = Flux.just(
                        new Client(1L, "Vasya", "Pypkin", 18),
                        new Client(2L, "Iva", "Pypkina", 19),
                        new Client(3L, "Inna", "Pypkina", 20)
                )
                .skip(Long.valueOf(start))
                .take(2); // Беремо тільки 2 елементи

        return ServerResponse
                .ok()
                .contentType(MediaType.APPLICATION_JSON)
                // Відправка потоку клієнтів
                .body(clients, Client.class);
    }

}