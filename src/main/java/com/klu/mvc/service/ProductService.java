package com.klu.mvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.data.repository.query.Param;

import com.klu.mvc.entity.Product;

public interface ProductService {
	Product saveProduct(Product product);

    List<Product> getAllProducts();

    Product getProductById(Long id);

    List<Product> getProductsByCategory(String category);

    Product updateProduct(Long id, Product product);

    void deleteProduct(Long id);
    
    List<Product> getProductsByPriceGreaterThan(double price);

    Optional<Product> getProductByName(String name);
    
    List<Product> findByNameLike(String name);
    
    List<String> findDistinctCategories();
}
