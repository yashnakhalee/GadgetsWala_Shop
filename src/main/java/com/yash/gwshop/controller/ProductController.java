package com.yash.gwshop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.yash.gwshop.entity.Product;
import com.yash.gwshop.repository.ProductRepository;

import jakarta.validation.Valid;

@RestController
public class ProductController {
	private final ProductRepository repository;
	
	public ProductController(ProductRepository repository) {
		this.repository = repository;
	} 
	@GetMapping("/products")
	public List<Product> getAll(){
		return repository.findAll();
		
	}
	@PostMapping("/products")
	public Product add(@Valid @RequestBody Product product){
		return repository.save(product);
	}

}
