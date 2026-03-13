package com.klu.mvc.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.klu.mvc.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

	// Custom Finder Methods
    List<Product> findByCategory(String category);

//    List<Product> findByPriceGreaterThan(double price);
    
    @Query("SELECT p FROM Product p WHERE p.price > :price ORDER BY p.category ASC, p.price ASC")
    List<Product> findByPriceGreaterThan(@Param("price") double price);
    
    @Query("SELECT p FROM Product p WHERE p.name LIKE CONCAT('%', :name, '%')")
    List<Product> findByNameLike(@Param("name") String name);

    Product findByName(String name);
    
    @Query("SELECT DISTINCT p.category FROM Product p ORDER BY p.category ASC")
    List<String> findDistinctCategories();
}
