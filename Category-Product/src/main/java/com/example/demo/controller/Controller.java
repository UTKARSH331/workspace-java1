package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.*;
import com.example.demo.Request.CategoryRequest;
import com.example.demo.service.CategoryService;

@RestController()
@RequestMapping("/category")
public class Controller {
	
	private final CategoryService categoryService_1;
	@Autowired
	CategoryService  categoryService;

	Controller(CategoryService categoryService_1) {
		this.categoryService_1 = categoryService_1;
	}
	
	@PostMapping("/create")
	public String createCategory(@RequestBody CategoryRequest categoryRequest) {
		return categoryService.saveCategory(categoryRequest);
	}

}
