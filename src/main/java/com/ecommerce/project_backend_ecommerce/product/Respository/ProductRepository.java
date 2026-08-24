package com.ecommerce.project_backend_ecommerce.product.Respository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecommerce.project_backend_ecommerce.product.module.Product;

import java.util.List;
import java.util.Optional;


@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByName(String name);

    List<Product> findByPrice(Double price);

    List<Product> findByPriceLessThanEqual(Double maxPrice);
}
