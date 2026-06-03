package com.arthur.sena.webflux.repository;

import org.springframework.data.r2dbc.repository.R2dbcRepository;

import com.arthur.sena.webflux.entities.Product;


public interface ProductRepository extends R2dbcRepository<Product, Integer> {
}
