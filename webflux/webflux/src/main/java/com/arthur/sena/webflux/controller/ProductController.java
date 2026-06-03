package com.arthur.sena.webflux.controller;

import java.time.Duration;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arthur.sena.webflux.entities.Product;
import com.arthur.sena.webflux.repository.ProductRepository;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Schedulers;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository repository;

    public ProductController(ProductRepository repository) {
        this.repository = repository;
    }

    /* Cenário 1: Simula um atraso de banco de dados de 100ms */
    @GetMapping("/delay")
    public Mono<String> getDelay() {
        return Mono.just("Delay completo").delayElement(Duration.ofMillis(100));
    }

    /* Cenário 2: Retorna todos os produtos do db com um payload extenso */
    @GetMapping("/heavy")
    public Flux<Product> getAllProducts() {
        return repository.findAll();
    }

    /* Cenário 3: Força o uso da CPU */
    @GetMapping("/cpu-stress")
    public Mono<Long> getCPUSstress() {
        return Mono.fromSupplier(() -> {
            long result = 0;

            for (int i = 0; i < 1_000_000; i++) {
                result += Math.sin(i) * Math.cos(i);
            }

            return result;
        });
    }

    /* Cenário 4: Simula a transição do modelo legado para o bloqueante */
    @GetMapping("/legacy")
    public Mono<String> getLegacy() {
        return Mono.fromRunnable(() -> executeLegacyOperation())
                .subscribeOn(Schedulers.boundedElastic())
                .thenReturn("Operação legada concluída");
    }

    public void executeLegacyOperation() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("Operação legada interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }
}
