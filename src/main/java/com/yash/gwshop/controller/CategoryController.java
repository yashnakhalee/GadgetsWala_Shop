package com.yash.gwshop.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.yash.gwshop.entity.Category;
import com.yash.gwshop.repository.CategoryRepository;

@RestController
public class CategoryController {
	private final CategoryRepository repository;
	
	public CategoryController(CategoryRepository repository) {
		this.repository = repository;
	}
	@GetMapping("/categories")
	public List<Category> getAll(){
		return repository.findAll();
		
	}

}
