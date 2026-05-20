package com.restaurant.ex4_ss5.service;

import com.restaurant.ex4_ss5.entity.Product;
import com.restaurant.ex4_ss5.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepository repository;

    public ProductServiceImpl(ProductRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Product> getAll() {
        return repository.findAll();
    }

    @Override
    public Product getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy sản phẩm"));
    }

    @Override
    public Product create(Product product) {

        return repository.save(product);
    }

    @Override
    public Product updateFull(Long id, Product product) {

        Product existing = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy sản phẩm"));

        existing.setName(product.getName());
        existing.setPrice(product.getPrice());

        return repository.save(existing);
    }

    @Override
    public Product updatePartial(Long id, Map<String, Object> updates) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy sản phẩm"));

        if (updates.containsKey("name")) {
            product.setName((String) updates.get("name"));
        }

        if (updates.containsKey("price")) {
            product.setPrice(
                    Double.parseDouble(updates.get("price").toString())
            );
        }

        return repository.save(product);
    }

    @Override
    public void delete(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy sản phẩm"));

        repository.delete(product);
    }
}