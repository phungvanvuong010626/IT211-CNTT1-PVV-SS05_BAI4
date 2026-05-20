package com.restaurant.ex4_ss5.service;

import com.restaurant.ex4_ss5.entity.Product;

import java.util.List;
import java.util.Map;

public interface ProductService {

    List<Product> getAll();

    Product getById(Long id);

    Product create(Product product);

    Product updateFull(Long id, Product product);

    Product updatePartial(Long id, Map<String, Object> updates);

    void delete(Long id);
}