package com.arthur.sena.mvc.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.arthur.sena.mvc.entities.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {

}
