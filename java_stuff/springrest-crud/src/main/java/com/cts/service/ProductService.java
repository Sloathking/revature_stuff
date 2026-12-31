package com.cts.service;

import java.util.List;
import java.util.Optional;

import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;

import com.cts.entity.Product;
import com.cts.repo.ProductRepo;

@Service
public class ProductService implements IProductService {
	
	final ProductRepo productRepo;
	private final Environment env;

	ProductService(ProductRepo productRepo, Environment env) {
		this.env = env;
		this.productRepo = productRepo;
	}

	@Override
	public List<Product> getAllProducts() {
		System.out.println("Application Name: " + env.getProperty("spring.application.name"));
		return productRepo.getAllProducts();
	}

	@Override
	public Optional<Product> getProductById(int id) {
		return productRepo.getProductById(id);
	}

	@Override
	public Product createProduct(Product product) {
		return productRepo.createProduct(product);
	}

	@Override
	public Product updateProductById(int id, String name, double price) {
		return productRepo.updateProductById(id, name, price);
	}

	@Override
	public void deleteProductById(int id) {
		productRepo.deleteProductById(id);
	}
}
