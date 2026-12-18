package com.example.demo.service;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.CategoryRepository;
import com.example.demo.Request.CategoryRequest;
import com.example.demo.Request.ProductRequest;
import com.example.demo.entity.CategoryEntity;
import com.example.demo.entity.ProductEntity;


@Service
public class CategoryService {
	
	@Autowired
	CategoryRepository categoryRepository;
	
	public String saveCategory( CategoryRequest categoryRequest) {
		CategoryEntity categoryEntity = new CategoryEntity();
		
		categoryEntity.setCat_desc(categoryRequest.getCat_desc());
		categoryEntity.setName(categoryRequest.getName());
		categoryEntity.setStatus(categoryRequest.getStatus());
		
		List<ProductRequest> products = categoryRequest.getProducts();
		
		List<ProductEntity > productForEntity  = new ArrayList<ProductEntity>();
		
		for (ProductRequest prodReq  : products) {
			ProductEntity entity = new  ProductEntity();
			entity.setName(prodReq.getName());
			entity.setProd_desc(prodReq.getProd_desc());
			entity.setPrice(prodReq.getPrice());
			entity.setStatus(prodReq.getStatus());
			
			// important point to remember set the parent category
			entity.setCategoryEntity(categoryEntity);
			
			productForEntity.add(entity);
		}
		
		categoryEntity.setProducts(productForEntity);
		
		CategoryEntity response = categoryRepository.save(categoryEntity);
		
		
		String message = null;
		if(response.getId() > 0) {
			message = " category create for " + response.getProducts().size() + " product and category id is " + response.getId();
			System.out.println(message);
		}
		
		return message;
	}

}
