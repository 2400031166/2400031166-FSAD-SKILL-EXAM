package com.klu.mvc.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klu.mvc.entity.Product;
import com.klu.mvc.exceptions.ProductNotFoundException;
import com.klu.mvc.repos.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

	@Autowired
    private ProductRepository productRepository;
	
	@Override
	public Product saveProduct(Product product) {
		// TODO Auto-generated method stub
		return productRepository.save(product);
	}

	@Override
	public List<Product> getAllProducts() {
		// TODO Auto-generated method stub
		return productRepository.findAll();
	}

	@Override
	public Product getProductById(Long id) {
		// TODO Auto-generated method stub
		Optional<Product> optional = productRepository.findById(id);
		return optional.orElseThrow(()-> new ProductNotFoundException(id+" Product Not found"));
	}

	@Override
	public List<Product> getProductsByCategory(String category) {
		// TODO Auto-generated method stub
		return productRepository.findByCategory(category);
	}

	@Override
	public Product updateProduct(Long id, Product product) {
		// TODO Auto-generated method stub
		Product existing = getProductById(id);
		if(existing != null) {
			existing.setName(product.getName());
            existing.setCategory(product.getCategory());
            existing.setPrice(product.getPrice());
            existing.setQuantity(product.getQuantity());
            return productRepository.save(existing);
		}
		return null;
	}

	@Override
	public void deleteProduct(Long id) {
		// TODO Auto-generated method stub
		productRepository.deleteById(id);
	}

	@Override
	public List<Product> getProductsByPriceGreaterThan(double price) {
		// TODO Auto-generated method stub
		return productRepository.findByPriceGreaterThan(price);
	}

	@Override
	public Optional<Product> getProductByName(String name) {
		// TODO Auto-generated method stub
		Optional<Product> product = Optional.ofNullable(productRepository.findByName(name));
		return Optional.of(product.orElseThrow(()->new ProductNotFoundException(name)));
//		return productRepository.findByName(name);
	}

	@Override
	public List<Product> findByNameLike(String name) {
		// TODO Auto-generated method stub
		return productRepository.findByNameLike(name);
	}

	@Override
	public List<String> findDistinctCategories() {
		// TODO Auto-generated method stub
		return productRepository.findDistinctCategories();
	}

}
