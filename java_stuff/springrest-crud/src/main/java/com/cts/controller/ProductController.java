package com.cts.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cts.entity.Product;
import com.cts.exception.ResourceNotFoundException;
import com.cts.service.IProductService;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

@RequestMapping("/api")
@RestController
public class ProductController {
	
	final IProductService productService;

	ProductController(IProductService productService) {
		this.productService = productService;
	}
	
	@GetMapping("/hello")
	public String printHello() {
		return "Hello Spring!";
	}
	
	@GetMapping("/products")
	public List<Product> printProducts() {
		return productService.getAllProducts();
	}
	
	@GetMapping("/products/{id}")
	public Product getProductById(@PathVariable int id) throws ResourceNotFoundException {
		return productService.getProductById(id).orElseThrow(
				() -> new ResourceNotFoundException("The requested product ID is not available: " + id)
				);
	}
	
	@PostMapping("/products")
	public Product addProduct(@RequestBody Product product) {
		return productService.createProduct(product);
	}
	
	@PutMapping("/products")
	public Product putProduct(@RequestBody Product product) {
		return productService.updateProductById(product.getId(), product.getName(), product.getPrice());
	}
	
	@DeleteMapping("/products/{id}")
	public void deleteProduct(@PathVariable int id) {
		productService.deleteProductById(id);
	}

}
