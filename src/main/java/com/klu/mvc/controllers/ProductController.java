package com.klu.mvc.controllers;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.klu.mvc.entity.Product;
import com.klu.mvc.exceptions.ProductNotFoundException;
import com.klu.mvc.service.ProductService;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/products")
public class ProductController {
	
	@Autowired
	private ProductService productService;
	
	// Create Product
    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        return productService.saveProduct(product);
    }

    // Get All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Get Product By ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id) {
    	Product product = productService.getProductById(id);
	    return ResponseEntity.ok(product);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<String> handleProductNotFound(ProductNotFoundException ex){
    	return new ResponseEntity<>(ex.getMessage(),HttpStatus.NOT_FOUND);
    }
    // Get Products By Category
    @GetMapping("/category/{category}")
    public List<Product> getProductsByCategory(@PathVariable String category) {
        return productService.getProductsByCategory(category);
    }

    // Update Product
    @PutMapping("/{id}")
    public Product updateProduct(@PathVariable Long id,
                                 @RequestBody Product product) {
        return productService.updateProduct(id, product);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return "Product deleted successfully!";
    }

    @GetMapping("/price-greater-than")
    public List<Product> getProductsByPrice(
            @RequestParam double price) {

        return productService.getProductsByPriceGreaterThan(price);
    }

    //  Get product by name
    @GetMapping("/by-name")
    public ResponseEntity<Optional<Product>> getProductByName(
            @RequestParam String name) {
    	Optional<Product> product = productService.getProductByName(name);
		return ResponseEntity.ok(product);
    }
    
    @GetMapping("/namelike/{name}")
    public List<Product> getAllProductNameLike(@PathVariable String name){
    	return productService.findByNameLike(name);
    }
    
    @GetMapping("/categories")
    public List<String> getAllCategories(){
    	return productService.findDistinctCategories();
    }
}
