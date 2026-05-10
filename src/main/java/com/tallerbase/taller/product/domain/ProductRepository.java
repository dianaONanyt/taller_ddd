package com.tallerbase.taller.product.domain;

import java.util.Optional;
import java.util.List;

public interface ProductRepository {
    Product save(Product product);

    Optional<Product> findById(ProductId id);

    List<Product> findAll();

}
