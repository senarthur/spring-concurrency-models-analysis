package com.arthur.sena.mvc.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.arthur.sena.mvc.entities.Product;
import com.arthur.sena.mvc.repository.ProductRepository;

@RestController
@RequestMapping("/products")
public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /* Cenário 1: Simula um atraso de banco de dados de 100ms */
    @GetMapping("/delay")
    public ResponseEntity<String> getDelay() throws InterruptedException {
        Thread.sleep(100);
        return ResponseEntity.ok().body("Delay completo");
    }

    /* Cenário 2: Retorna todos os produtos do db com um payload extenso */
    @GetMapping("/heavy")
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    /* Cenário 3: Força o uso da CPU */
    @GetMapping("/cpu-stress")
    public long getCPUSstress() {
        long result = 0;

        for (int i = 0; i < 1_000_000; i++) {
            result += Math.sin(i) * Math.cos(i);
        }

        return result;
    }

    /* Cenário 4: Simula a transição do modelo legado para o bloqueante */
    @GetMapping("/legacy")
    public ResponseEntity<String> getLegacyResponseEntity() {
        executeLegacyOperation();
        return ResponseEntity.ok("Operação legada concluída");
    }

    private void executeLegacyOperation() {
        try {
            Thread.sleep(100);
        } catch (InterruptedException e) {
            System.out.println("Operação legada interrompida: " + e.getMessage());
            Thread.currentThread().interrupt();
        }
    }

}
