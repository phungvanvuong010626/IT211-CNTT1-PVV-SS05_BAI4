package com.restaurant.ex4_ss5.repository;

import com.restaurant.ex4_ss5.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}